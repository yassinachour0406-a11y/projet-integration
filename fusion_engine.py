import csv
import os
import math
import shutil
from datetime import date, datetime
from pathlib import Path

import pyodbc


# ---------------- CONFIGURATION ----------------

DOSSIER = Path(os.getenv("ACCESS_DATA_DIR", "data"))

GROUPES = {
    "2020_2021": {
        "sources": [
            DOSSIER / "Base 2021 (6_10_21).accdb",
            DOSSIER / "Base 2021.accdb",
        ],
        "union": DOSSIER / "union1.accdb",
    },
    "2021_2022": {
        "sources": [
            DOSSIER / "Base2122_vers_octobre.accdb",
            DOSSIER / "Base2122_vers_octobre_Backup.accdb",
            DOSSIER / "Base2122_fini.accdb",
            DOSSIER / "BD-PFE-SFE-2122.accdb",
        ],
        "union": DOSSIER / "union2.accdb",
    },
}

T_DATE = "T400-Date"
T_ENS = "T21Enseignant"
T_STAGE = "T400-Stage"
T_ETUD = "T26-Etudiant"
T_SOC = "Societe" # Ajout de la table Societe

FK_ENS_STAGE = [
    "code enseignat",
    "enseignant_encad_2",
    "code_enseignant_r",
    "code Président",
    "codeMembre",
]

CHAMPS_STAGE = [
    "Date",
    "Séance",
    "Salle",
    "code enseignat",
    "enseignant_encad_2",
    "code_enseignant_r",
    "code Président",
    "codeMembre",
    "notestage",
    "stage_valide",
    "Reservation_et_Signature",
    "Reservation_et_Signature1",
]


# ---------------- OUTILS ACCESS ----------------

def q(nom):
    # Protège les noms Access.
    return "[" + str(nom).replace("]", "]]") + "]"


def connexion(fichier):
    # Ouvre la base Access.
    chaine = (
        r"DRIVER={Microsoft Access Driver (*.mdb, *.accdb)};"
        rf"DBQ={fichier};"
    )
    return pyodbc.connect(chaine)


def colonnes(cnx, table):
    # Lit les colonnes sans cursor.columns().
    cur = cnx.cursor()
    cur.execute(f"SELECT * FROM {q(table)} WHERE 1=0")
    return [col[0] for col in cur.description]


def lire(cnx, table):
    # Retourne les lignes comme dictionnaires.
    cols = colonnes(cnx, table)
    cur = cnx.cursor()
    cur.execute(f"SELECT * FROM {q(table)}")
    return [dict(zip(cols, ligne)) for ligne in cur.fetchall()]


# ---------------- OUTILS DE NETTOYAGE ----------------

def vide(valeur):
    if valeur is None:
        return True
    if isinstance(valeur, str):
        return valeur.strip() == ""
    if isinstance(valeur, float):
        return math.isnan(valeur)
    return False


def rempli(valeur):
    # 0 est considéré comme vide pour les relations.
    if vide(valeur):
        return False
    return str(valeur).strip() != "0"


def texte(valeur):
    # Normalise un texte pour comparer.
    if vide(valeur):
        return ""
    return " ".join(str(valeur).strip().lower().split())


def code_relation(valeur):
    # Transforme 12, 12.0 et "12" en "12".
    if not rempli(valeur):
        return None

    texte_code = str(valeur).strip().replace(",", ".")

    try:
        nombre = float(texte_code)
        if nombre.is_integer():
            return str(int(nombre))
    except ValueError:
        pass

    return texte_code


def cle_date(valeur):
    # Normalise une date.
    if vide(valeur):
        return ""
    if isinstance(valeur, datetime):
        return valeur.date().isoformat()
    if isinstance(valeur, date):
        return valeur.isoformat()
    return texte(valeur)


def meilleure_valeur(a, b):
    # Garde une valeur remplie.
    if vide(a):
        return b
    if vide(b):
        return a

    # Pour les textes, garde le plus complet.
    if isinstance(a, str) and isinstance(b, str):
        return b if len(b.strip()) >= len(a.strip()) else a

    # La source suivante est considérée plus récente.
    return b


def fusion_lignes(a, b, cols):
    # Complète une ligne avec l'autre.
    resultat = dict(a)
    for col in cols:
        resultat[col] = meilleure_valeur(
            resultat.get(col),
            b.get(col),
        )
    return resultat


def corriger_date(valeur):
    # Les dates impossibles deviennent NULL.
    if not rempli(valeur):
        return None

    if isinstance(valeur, (date, datetime)):
        return valeur if valeur.year >= 1900 else None

    if isinstance(valeur, (int, float)):
        return None

    formats = [
        "%d/%m/%Y",
        "%d/%m/%y",
        "%Y-%m-%d",
        "%Y/%m/%d",
        "%d-%m-%Y",
        "%Y-%m-%d %H:%M:%S",
        "%d/%m/%Y %H:%M:%S",
    ]

    for format_date in formats:
        try:
            resultat = datetime.strptime(str(valeur).strip(), format_date)
            return resultat if resultat.year >= 1900 else None
        except ValueError:
            pass

    return None


# ---------------- FUSION DES DATES ----------------

def fusion_dates(sources):
    resultat = []
    dates_connues = {}
    mapping = {}
    nouveau_code = 1

    for source in sources:
        with connexion(source) as cnx:
            for ligne in lire(cnx, T_DATE):
                ancien_code = ligne.get("code date")
                cle = cle_date(ligne.get("date"))

                if not cle:
                    continue

                if cle not in dates_connues:
                    nouvelle = dict(ligne)
                    nouvelle["code date"] = nouveau_code
                    nouveau_code += 1

                    dates_connues[cle] = nouvelle
                    resultat.append(nouvelle)

                mapping[(str(source), ancien_code)] = (
                    dates_connues[cle]["code date"]
                )

    return resultat, mapping


# ---------------- FUSION DES SOCIETES ----------------

def cle_societe(ligne):
    nom = texte(ligne.get("soc_nom"))
    if nom:
        return nom
    return None

def fusion_societes(sources):
    resultat = []
    societes_connues = {}
    mapping = {}
    nouveau_code = 1

    for source in sources:
        with connexion(source) as cnx:
            try:
                cols = colonnes(cnx, T_SOC)
                lignes_soc = lire(cnx, T_SOC)
            except pyodbc.Error:
                # Si la table n'existe pas ou est vide dans cette source, on passe
                continue

            for ligne in lignes_soc:
                ancien_code = ligne.get("soc_ID")
                cle = cle_societe(ligne)

                # Si pas de nom exploitable, on utilise l'ID comme fallback pour ne rien perdre
                if not cle:
                    if not rempli(ancien_code): continue
                    cle = f"id_{ancien_code}"

                if cle not in societes_connues:
                    nouvelle = dict(ligne)
                    nouvelle["soc_ID"] = nouveau_code
                    nouveau_code += 1

                    societes_connues[cle] = nouvelle
                    resultat.append(nouvelle)

                else:
                    ancienne = societes_connues[cle]
                    fusionnee = fusion_lignes(ancienne, ligne, cols)
                    fusionnee["soc_ID"] = ancienne["soc_ID"]

                    ancienne.clear()
                    ancienne.update(fusionnee)

                ancien_normalise = code_relation(ancien_code)

                if ancien_normalise is not None:
                    mapping[(str(source), ancien_normalise)] = (
                        societes_connues[cle]["soc_ID"]
                    )

    return resultat, mapping


# ---------------- FUSION DES ENSEIGNANTS ----------------

def cle_enseignant(ligne):
    # Identifiant, sinon CIN, sinon nom et prénom.
    identifiant = texte(ligne.get("Identifiant"))
    if identifiant:
        return ("id", identifiant)

    cin = texte(ligne.get("CIN"))
    if cin:
        return ("cin", cin)

    return (
        "nom",
        texte(ligne.get("Nom Enseignant")),
        texte(ligne.get("Prénom Enseignant")),
    )


def fusion_enseignants(sources):
    resultat = []
    enseignants_connus = {}
    mapping = {}
    nouveau_code = 1

    for source in sources:
        with connexion(source) as cnx:
            cols = colonnes(cnx, T_ENS)

            for ligne in lire(cnx, T_ENS):
                ancien_code = ligne.get("Code Enseignant")
                cle = cle_enseignant(ligne)

                if not any(cle[1:]):
                    continue

                if cle not in enseignants_connus:
                    nouvelle = dict(ligne)
                    nouvelle["Code Enseignant"] = nouveau_code
                    nouveau_code += 1

                    enseignants_connus[cle] = nouvelle
                    resultat.append(nouvelle)

                else:
                    ancienne = enseignants_connus[cle]
                    fusionnee = fusion_lignes(ancienne, ligne, cols)
                    fusionnee["Code Enseignant"] = (
                        ancienne["Code Enseignant"]
                    )

                    ancienne.clear()
                    ancienne.update(fusionnee)

                ancien_normalise = code_relation(ancien_code)

                if ancien_normalise is not None:
                    mapping[(str(source), ancien_normalise)] = (
                        enseignants_connus[cle]["Code Enseignant"]
                    )

    return resultat, mapping


# ---------------- FUSION DES STAGES ----------------

def score_stage(stage):
    # Plus il y a de champs remplis, plus le stage est complet.
    score_important = sum(
        rempli(stage.get(champ))
        for champ in CHAMPS_STAGE
    )

    score_total = sum(
        rempli(valeur)
        for nom, valeur in stage.items()
        if nom != "codeSujet"
    )

    return score_important, score_total


def fusion_stages(sources, map_dates, map_ens, map_soc):
    resultat = []
    stages_connus = {}
    mapping = {}

    for source in sources:
        with connexion(source) as cnx:
            cols = colonnes(cnx, T_STAGE)

            for ligne_source in lire(cnx, T_STAGE):
                ligne = dict(ligne_source)
                ancien_sujet = ligne.get("codeSujet")

                if vide(ancien_sujet):
                    continue

                sujet = str(ancien_sujet).strip()
                ligne["codeSujet"] = sujet

                # Remplace le code Date.
                ancienne_date = ligne.get("Date")
                if rempli(ancienne_date):
                    ligne["Date"] = map_dates.get(
                        (str(source), ancienne_date),
                        None,
                    )

                # Remplace le code Societe
                ancien_soc = code_relation(ligne.get("soc_ID"))
                if ancien_soc is not None:
                    ligne["soc_ID"] = map_soc.get(
                        (str(source), ancien_soc),
                        None,
                    )

                # Remplace tous les codes Enseignant.
                for champ in FK_ENS_STAGE:
                    ancien_code = code_relation(ligne.get(champ))

                    if ancien_code is None:
                        ligne[champ] = None
                    else:
                        ligne[champ] = map_ens.get(
                            (str(source), ancien_code),
                            None,
                        )

                # Un seul stage par codeSujet.
                if sujet not in stages_connus:
                    stages_connus[sujet] = dict(ligne)
                    resultat.append(stages_connus[sujet])

                else:
                    ancienne = stages_connus[sujet]

                    if score_stage(ligne) >= score_stage(ancienne):
                        principale, autre = ligne, ancienne
                    else:
                        principale, autre = ancienne, ligne

                    fusionnee = fusion_lignes(
                        principale,
                        autre,
                        cols,
                    )
                    fusionnee["codeSujet"] = sujet

                    ancienne.clear()
                    ancienne.update(fusionnee)

                mapping[(str(source), ancien_sujet)] = sujet

    return resultat, mapping, stages_connus


# ---------------- FUSION DES ETUDIANTS ----------------

def fusion_etudiants(sources, map_stages, stages):
    resultat = []
    etudiants_connus = {}
    conflits = []

    for source in sources:
        with connexion(source) as cnx:
            cols = colonnes(cnx, T_ETUD)

            for ligne_source in lire(cnx, T_ETUD):
                ligne = dict(ligne_source)
                identifiant = ligne.get("Identifiant")

                if vide(identifiant):
                    continue

                cle = texte(identifiant)
                ancien_sujet = ligne.get("codeSujet")

                if rempli(ancien_sujet):
                    ligne["codeSujet"] = map_stages.get(
                        (str(source), ancien_sujet),
                        str(ancien_sujet).strip(),
                    )

                if cle not in etudiants_connus:
                    etudiants_connus[cle] = dict(ligne)
                    resultat.append(etudiants_connus[cle])
                    continue

                ancienne = etudiants_connus[cle]
                sujet_a = ancienne.get("codeSujet")
                sujet_b = ligne.get("codeSujet")

                autres_cols = [
                    col for col in cols
                    if col != "codeSujet"
                ]

                fusionnee = fusion_lignes(
                    ancienne,
                    ligne,
                    autres_cols,
                )

                # Choix du meilleur codeSujet.
                if not rempli(sujet_a):
                    sujet_final = sujet_b
                elif not rempli(sujet_b):
                    sujet_final = sujet_a
                elif str(sujet_a).strip() == str(sujet_b).strip():
                    sujet_final = sujet_a
                else:
                    score_a = score_stage(
                        stages.get(str(sujet_a).strip(), {})
                    )
                    score_b = score_stage(
                        stages.get(str(sujet_b).strip(), {})
                    )

                    sujet_final = sujet_b if score_b >= score_a else sujet_a

                    conflits.append({
                        "Identifiant": identifiant,
                        "sujet_1": sujet_a,
                        "score_1": score_a,
                        "sujet_2": sujet_b,
                        "score_2": score_b,
                        "sujet_retenu": sujet_final,
                    })

                fusionnee["Identifiant"] = ancienne["Identifiant"]
                fusionnee["codeSujet"] = sujet_final

                ancienne.clear()
                ancienne.update(fusionnee)

    return resultat, conflits


# ---------------- ECRITURE DANS LA BASE UNION ----------------

def inserer(cnx, table, ligne, cols):
    # Insère une ligne dans l'ordre réel des colonnes.
    valeurs = []

    noms_dates = {
        "date",
        "datedepos",
        "stage_datedeb",
        "stage_datefin",
        "stage_dateauto",
        "naidate",
    }

    zero_vers_null = {
        "enseignant_encad_2",
        "codemembre",
        "socencad_id",
        "soc_id",
    }

    for col in cols:
        valeur = ligne.get(col)

        if col.lower() in zero_vers_null and str(valeur).strip() == "0":
            valeur = None

        if col.lower() in noms_dates:
            valeur = corriger_date(valeur)

        if isinstance(valeur, float) and math.isnan(valeur):
            valeur = None

        valeurs.append(valeur)

    marqueurs = ", ".join(["?"] * len(cols))
    sql = f"INSERT INTO {q(table)} VALUES ({marqueurs})"
    cnx.cursor().execute(sql, *valeurs)


def remplacer_tables(base_union, dates, societes, enseignants, stages, etudiants):
    cnx = connexion(base_union)

    try:
        cols_date = colonnes(cnx, T_DATE)
        cols_soc = colonnes(cnx, T_SOC)
        cols_ens = colonnes(cnx, T_ENS)
        cols_stage = colonnes(cnx, T_STAGE)
        cols_etud = colonnes(cnx, T_ETUD)

        # Certaines bases Access contiennent des tables liées supplémentaires
        # (par exemple SocieteEncad / SpecialSoc) qui doivent être vidées avant
        # les tables parentes. On tente plusieurs passes pour laisser les
        # dépendances se libérer sans supposer l'ordre exact des relations.
        tables_a_vider = [
            T_ETUD,
            T_STAGE,
            T_ENS,
            "SocieteEncad",
            "SpecialSoc",
            T_SOC,
            T_DATE,
        ]

        restantes = list(dict.fromkeys(tables_a_vider))
        while restantes:
            prochaine = []
            progression = False

            for table in restantes:
                try:
                    cnx.cursor().execute(f"DELETE FROM {q(table)}")
                    progression = True
                except pyodbc.Error:
                    prochaine.append(table)

            if not progression:
                tables_non_vides = ", ".join(prochaine)
                raise RuntimeError(
                    "Impossible de vider les tables Access liées : "
                    f"{tables_non_vides}"
                )

            restantes = prochaine

        # Insertion dans l'ordre des relations
        for ligne in dates:
            inserer(cnx, T_DATE, ligne, cols_date)

        for ligne in societes:
            inserer(cnx, T_SOC, ligne, cols_soc)

        for ligne in enseignants:
            inserer(cnx, T_ENS, ligne, cols_ens)

        for ligne in stages:
            inserer(cnx, T_STAGE, ligne, cols_stage)

        for ligne in etudiants:
            inserer(cnx, T_ETUD, ligne, cols_etud)

        cnx.commit()

    except Exception:
        cnx.rollback()
        raise

    finally:
        cnx.close()


# ---------------- RAPPORT ET LANCEMENT ----------------

def rapport(nom, conflits):
    # Crée un petit rapport CSV.
    dossier = Path("rapports")
    dossier.mkdir(exist_ok=True)
    fichier = dossier / f"conflits_{nom}.csv"

    if not conflits:
        fichier.write_text("aucun conflit\n", encoding="utf-8-sig")
        return

    with fichier.open("w", newline="", encoding="utf-8-sig") as f:
        writer = csv.DictWriter(f, fieldnames=conflits[0].keys())
        writer.writeheader()
        writer.writerows(conflits)


def traiter(nom, sources, union):
    print("\nTraitement :", nom)

    for fichier in sources:
        if not fichier.exists():
            raise FileNotFoundError(fichier)

    if union.exists():
        base_union = union
    else:
        base_union = union
        shutil.copy2(sources[0], base_union)

    dates, map_dates = fusion_dates(sources)
    societes, map_soc = fusion_societes(sources)
    enseignants, map_ens = fusion_enseignants(sources)
    stages, map_stages, stages_par_code = fusion_stages(
        sources,
        map_dates,
        map_ens,
        map_soc,
    )
    etudiants, conflits = fusion_etudiants(
        sources,
        map_stages,
        stages_par_code,
    )

    remplacer_tables(
        base_union,
        dates,
        societes,
        enseignants,
        stages,
        etudiants,
    )

    rapport(nom, conflits)

    stats = {
        "dates": len(dates),
        "societes": len(societes),
        "enseignants": len(enseignants),
        "stages": len(stages),
        "etudiants": len(etudiants),
        "conflits": len(conflits),
        "fichiers_sources": len(sources),
        "base_finale": str(base_union),
    }

    print("Dates :", stats["dates"])
    print("Societes :", stats["societes"])
    print("Enseignants :", stats["enseignants"])
    print("Stages :", stats["stages"])
    print("Etudiants :", stats["etudiants"])
    print("Conflits :", stats["conflits"])
    print("Base finale :", base_union)

    return stats


def main():
    for nom, config in GROUPES.items():
        traiter(
            nom,
            config["sources"],
            config["union"],
        )

    print("\nFusion terminée.")


if __name__ == "__main__":
    main()