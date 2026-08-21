import json
import os
import subprocess
import threading
from pathlib import Path

import pymysql
from flask import Flask, jsonify, render_template, request, session
from werkzeug.utils import secure_filename

import fusion_engine

app = Flask(__name__)
app.secret_key = os.getenv("SECRET_KEY", "change-me-in-production")
app.config["UPLOAD_FOLDER"] = "uploads"
app.config["OUTPUT_FOLDER"] = "outputs"

UPLOAD_FOLDER = Path(app.config["UPLOAD_FOLDER"])
OUTPUT_FOLDER = Path(app.config["OUTPUT_FOLDER"])
TALEND_ROOT = Path("talend_job")

UPLOAD_FOLDER.mkdir(exist_ok=True)
OUTPUT_FOLDER.mkdir(exist_ok=True)

# Default MySQL config (from Talend Default.properties)
DEFAULT_MYSQL = {
    "host": os.getenv("MYSQL_HOST", "127.0.0.1"),
    "port": os.getenv("MYSQL_PORT", "3306"),
    "database": os.getenv("MYSQL_DATABASE", "gestion_stages"),
    "user": os.getenv("MYSQL_USER", "root"),
    "password": os.getenv("MYSQL_PASSWORD", ""),
}


def get_mysql_config():
    """Returns the MySQL config from session or defaults."""
    return {
        "host": session.get("mysql_host", DEFAULT_MYSQL["host"]),
        "port": session.get("mysql_port", DEFAULT_MYSQL["port"]),
        "database": session.get("mysql_database", DEFAULT_MYSQL["database"]),
        "user": session.get("mysql_user", DEFAULT_MYSQL["user"]),
        "password": session.get("mysql_password", DEFAULT_MYSQL["password"]),
    }


def get_mysql_connection():
    """Opens a PyMySQL connection using current config."""
    cfg = get_mysql_config()
    return pymysql.connect(
        host=cfg["host"],
        port=int(cfg["port"]),
        database=cfg["database"],
        user=cfg["user"],
        password=cfg["password"],
        charset="utf8mb4",
        cursorclass=pymysql.cursors.DictCursor,
    )


# ---- Talend helpers ----

def trouver_job_talend():
    if not TALEND_ROOT.exists():
        return None
    extensions = [".bat"] if os.name == "nt" else [".sh"]
    candidats = []
    for extension in extensions:
        candidats.extend(sorted(TALEND_ROOT.rglob(f"*{extension}")))
    if len(candidats) >= 1:
        return candidats[0]
    return None


def verifier_export_talend(talend_job_path):
    export_root = talend_job_path.parent.parent
    lib_folder = export_root / "lib"
    if not lib_folder.exists():
        return (
            "Le job Talend a été trouvé, mais le dossier lib manque dans l'export. "
            "Réexportez le job en mode Autonomous Job avec toutes les dépendances "
            "pour obtenir le dossier lib et le fichier routines.jar."
        )
    return None


# ---- Routes ----

@app.route("/")
def home():
    return render_template("index.html")


@app.route("/api/mysql-config", methods=["GET", "POST"])
def mysql_config():
    if request.method == "POST":
        data = request.get_json() or {}
        session["mysql_host"] = data.get("host", DEFAULT_MYSQL["host"])
        session["mysql_port"] = data.get("port", DEFAULT_MYSQL["port"])
        session["mysql_database"] = data.get("database", DEFAULT_MYSQL["database"])
        session["mysql_user"] = data.get("user", DEFAULT_MYSQL["user"])
        session["mysql_password"] = data.get("password", DEFAULT_MYSQL["password"])
        return jsonify({"success": True, "message": "Configuration MySQL sauvegardée."})

    return jsonify({"success": True, "config": get_mysql_config()})


@app.route("/api/fusion", methods=["POST"])
def fusionner_bases():
    try:
        annee = request.form.get("annee", "").strip()
        fichiers = request.files.getlist("fichiers_accdb")

        if not annee:
            return jsonify({"success": False, "message": "Veuillez saisir l'année académique."}), 400

        if not fichiers:
            return jsonify({"success": False, "message": "Veuillez sélectionner au moins un fichier."}), 400

        chemins_sources = []
        for fichier in fichiers:
            if not fichier or not fichier.filename:
                continue
            extension = Path(fichier.filename).suffix.lower()
            if extension not in {".accdb", ".mdb", ".accde"}:
                continue

            filename = secure_filename(fichier.filename)
            chemin_sauvegarde = UPLOAD_FOLDER / f"{annee}_{filename}"
            fichier.save(chemin_sauvegarde)
            chemins_sources.append(chemin_sauvegarde)

        if not chemins_sources:
            return jsonify({"success": False, "message": "Aucun fichier Access valide fourni."}), 400

        # Name the union file with year pattern so Talend tFileList can parse it
        fichier_union = OUTPUT_FOLDER / f"union_{annee}.accdb"
        stats = fusion_engine.traiter(annee, chemins_sources, fichier_union)

        return jsonify(
            {
                "success": True,
                "message": f"Fusion réussie pour l'année {annee}.",
                "fichier_resultat": str(fichier_union),
                "stats": stats,
            }
        )

    except Exception as exc:
        return jsonify({"success": False, "message": f"Erreur lors de la fusion : {exc}"}), 500


@app.route("/api/integration", methods=["POST"])
def executer_job_talend():
    """Execute the Talend job with correct context parameters."""
    try:
        talend_job_path = trouver_job_talend()

        if talend_job_path is None:
            return jsonify(
                {
                    "success": False,
                    "message": (
                        "Aucun lanceur Talend n'a été trouvé dans talend_job. "
                        "Exportez le job en mode Autonomous Job pour obtenir un fichier .bat"
                        " sous Windows ou .sh sous Linux/Mac."
                    ),
                }
            ), 404

        export_error = verifier_export_talend(talend_job_path)
        if export_error:
            return jsonify({"success": False, "message": export_error}), 400

        # Build the command
        commande = []
        if os.name == "nt" and talend_job_path.suffix.lower() == ".bat":
            commande = ["cmd", "/c", str(talend_job_path)]
        elif talend_job_path.suffix.lower() == ".sh":
            commande = ["bash", str(talend_job_path)]
        else:
            commande = [str(talend_job_path)]

        # Pass data_dir = absolute path to outputs folder (where union_*.accdb files are)
        data_dir = str(OUTPUT_FOLDER.resolve())
        commande.extend(["--context_param", f"data_dir={data_dir}"])

        # Pass MySQL context parameters
        mysql_cfg = get_mysql_config()
        commande.extend(["--context_param", f"mysql_host={mysql_cfg['host']}"])
        commande.extend(["--context_param", f"mysql_port={mysql_cfg['port']}"])
        commande.extend(["--context_param", f"mysql_database={mysql_cfg['database']}"])
        commande.extend(["--context_param", f"mysql_user={mysql_cfg['user']}"])
        commande.extend(["--context_param", f"mysql_password={mysql_cfg['password']}"])

        process = subprocess.run(
            commande,
            capture_output=True,
            text=True,
            timeout=600,  # 10 min timeout
        )

        # Format logs like Talend console output
        logs = process.stdout or ""
        errors = process.stderr or ""

        if process.returncode == 0:
            # HOTFIX: The Talend job doesn't have a sub-job for `societe`.
            # We must import `societe` and `societe_source` manually from Access to MySQL.
            try:
                import pyodbc
                mysql_conn = get_mysql_connection()
                with mysql_conn.cursor() as mcur:
                    for accdb in OUTPUT_FOLDER.glob("*.accdb"):
                        # Extraire l'année académique du nom du fichier (ex: union_2020_2021.accdb -> 2020_2021 ou 2020-2021)
                        annee_base = accdb.stem.replace('union_', '')
                        annee_dash = annee_base.replace('_', '-')
                        
                        # Chercher l'id_annee dans MySQL avec les deux formats possibles
                        mcur.execute("SELECT id_annee FROM annee_academique WHERE libelle = %s OR libelle = %s", (annee_base, annee_dash))
                        annee_row = mcur.fetchone()
                        
                        if not annee_row:
                            errors += f"\n[PYTHON_HOTFIX] Avertissement : Année académique non trouvée pour le fichier {accdb.name} (testé: {annee_base} et {annee_dash}). Import des sociétés ignoré pour ce fichier.\n"
                            continue
                        id_annee = annee_row["id_annee"]
                        logs += f"\n[PYTHON_HOTFIX] Année {id_annee} trouvée pour le fichier {accdb.name}\n"

                        # Fonction pour normaliser les codes (comme Talend)
                        def normalize_id(val):
                            if val is None: return None
                            texte_val = str(val).strip().replace(",", ".")
                            try:
                                n = float(texte_val)
                                if n.is_integer():
                                    return str(int(n))
                            except ValueError:
                                pass
                            return texte_val

                        conn_str = (
                            r"DRIVER={Microsoft Access Driver (*.mdb, *.accdb)};"
                            rf"DBQ={accdb.resolve()};"
                        )
                        aconn = pyodbc.connect(conn_str)
                        acur = aconn.cursor()
                        
                        # Import societe depuis Access
                        acur.execute("SELECT soc_ID, soc_nom FROM Societe")
                        for row in acur.fetchall():
                            soc_id_source = normalize_id(row[0])
                            soc_nom = str(row[1]).strip() if row[1] else f"Societe_Inconnue_{soc_id_source}"
                            cle = soc_nom.lower()
                            
                            # Inserer dans societe si elle n'existe pas
                            mcur.execute("SELECT id_societe FROM societe WHERE cle_societe = %s", (cle,))
                            mysql_soc = mcur.fetchone()
                            
                            if not mysql_soc:
                                mcur.execute(
                                    "INSERT INTO societe (cle_societe, nom, date_creation, date_modification) VALUES (%s, %s, NOW(), NOW())",
                                    (cle, soc_nom)
                                )
                                mysql_soc_id = mcur.lastrowid
                            else:
                                mysql_soc_id = mysql_soc["id_societe"]
                                
                            # Inserer dans societe_source
                            mcur.execute(
                                "INSERT IGNORE INTO societe_source (id_annee, societe_id_source, fichier_source, id_societe) VALUES (%s, %s, %s, %s)",
                                (id_annee, soc_id_source, accdb.name, mysql_soc_id)
                            )
                            
                        # Récupérer le mapping des enseignants pour cette année
                        mcur.execute("SELECT enseignant_id_source, id_enseignant FROM enseignant_source WHERE id_annee = %s", (id_annee,))
                        ens_map = {str(r["enseignant_id_source"]).strip(): r["id_enseignant"] for r in mcur.fetchall()}
                        
                        # Update stage avec le soc_ID et code enseignat car Talend a des soucis de jointure
                        try:
                            # Attention: Access utilise des crochets [], pas des backticks `
                            acur.execute("SELECT codeSujet, soc_ID, [code enseignat] FROM [T400-Stage]")
                            for row in acur.fetchall():
                                code_sujet = normalize_id(row[0])
                                soc_id_source = normalize_id(row[1])
                                code_encadrant = normalize_id(row[2])
                                
                                if code_sujet:
                                    updates = []
                                    params = []
                                    
                                    if soc_id_source:
                                        updates.append("societe_id_source = %s")
                                        params.append(soc_id_source)
                                        
                                    if code_encadrant and code_encadrant in ens_map:
                                        updates.append("id_encadrant = %s")
                                        params.append(ens_map[code_encadrant])
                                        
                                    if updates:
                                        params.extend([id_annee, code_sujet, str(row[0]).strip()])
                                        query = f"UPDATE stage SET {', '.join(updates)} WHERE id_annee = %s AND (code_sujet_source = %s OR code_sujet_source = %s)"
                                        mcur.execute(query, tuple(params))
                                        
                        except Exception as e:
                            errors += f"\n[PYTHON_HOTFIX] Erreur lors de la maj des stages : {str(e)}\n"
                            
                        aconn.close()
                    mysql_conn.commit()
                mysql_conn.close()
                logs += "\n[PYTHON_HOTFIX] Import des sociétés terminé avec succès.\n"
            except Exception as e:
                errors += f"\n[PYTHON_HOTFIX] Erreur lors de l'import des sociétés : {str(e)}\n"

            return jsonify(
                {
                    "success": True,
                    "message": "Intégration exécutée avec succès.",
                    "logs": logs,
                    "errors": errors,
                    "return_code": 0,
                }
            )

        return jsonify(
            {
                "success": False,
                "message": "Erreur lors de l'exécution du job Talend.",
                "logs": logs,
                "errors": errors,
                "return_code": process.returncode,
            }
        ), 500

    except subprocess.TimeoutExpired:
        return jsonify({"success": False, "message": "Le job Talend a dépassé le délai d'exécution (10 min)."}), 504
    except Exception as exc:
        return jsonify({"success": False, "message": f"Erreur système : {exc}"}), 500


@app.route("/api/job-status")
def job_status():
    """List output files ready for integration."""
    fichiers = []
    if OUTPUT_FOLDER.exists():
        for f in sorted(OUTPUT_FOLDER.glob("*.accdb")):
            fichiers.append({
                "nom": f.name,
                "chemin": str(f),
                "taille_mo": round(f.stat().st_size / (1024 * 1024), 2),
            })
    return jsonify({"success": True, "fichiers": fichiers})


@app.route("/api/analyse")
def analyse_donnees():
    """Read analytics data from MySQL."""
    try:
        conn = get_mysql_connection()
        result = {}

        with conn.cursor() as cur:
            # KPIs (using direct counts since vw_kpis might not exist)
            try:
                kpis = {}
                cur.execute("SELECT COUNT(*) AS c FROM societe")
                kpis["total_societes"] = cur.fetchone()["c"]
                cur.execute("SELECT COUNT(*) AS c FROM stage")
                kpis["total_stages"] = cur.fetchone()["c"]
                cur.execute("SELECT COUNT(*) AS c FROM etudiant")
                kpis["total_etudiants"] = cur.fetchone()["c"]
                cur.execute("SELECT COUNT(*) AS c FROM enseignant")
                kpis["total_enseignants"] = cur.fetchone()["c"]
                result["kpis"] = kpis
            except Exception as e:
                result["kpis"] = {}

            # Stages par année
            try:
                cur.execute("""
                    SELECT a.libelle AS annee, COUNT(*) AS total
                    FROM stage st
                    LEFT JOIN annee_academique a ON a.id_annee = st.id_annee
                    GROUP BY a.libelle
                    ORDER BY a.libelle
                """)
                result["stages_par_annee"] = cur.fetchall()
            except Exception:
                result["stages_par_annee"] = []

            # Sociétés les plus actives (top 10)
            try:
                cur.execute("""
                    SELECT soc.nom AS societe, COUNT(st.id_stage) AS total_stages
                    FROM stage st
                    LEFT JOIN societe_source ss
                        ON ss.id_annee = st.id_annee
                       AND ss.societe_id_source COLLATE utf8mb4_unicode_ci = st.societe_id_source COLLATE utf8mb4_unicode_ci
                    LEFT JOIN societe soc ON soc.id_societe = ss.id_societe
                    WHERE soc.nom IS NOT NULL AND soc.nom != ''
                    GROUP BY soc.nom
                    ORDER BY total_stages DESC
                    LIMIT 10
                """)
                result["top_societes"] = cur.fetchall()
            except Exception as e:
                print("Error in top_societes:", e)
                result["top_societes"] = []

            # Enseignants les plus actifs (top 10 encadrants)
            try:
                cur.execute("""
                    SELECT CONCAT(e.nom, ' ', COALESCE(e.prenom, '')) AS enseignant,
                           COUNT(*) AS total
                    FROM stage st
                    JOIN enseignant e ON e.id_enseignant = st.id_encadrant
                    WHERE e.nom IS NOT NULL AND e.nom != ''
                    GROUP BY e.id_enseignant, e.nom, e.prenom
                    ORDER BY total DESC
                    LIMIT 10
                """)
                result["top_encadrants"] = cur.fetchall()
            except Exception:
                result["top_encadrants"] = []

            # Étudiants par année
            try:
                cur.execute("""
                    SELECT a.libelle AS annee, COUNT(DISTINCT es.id_etudiant) AS total
                    FROM etudiant_source es
                    LEFT JOIN annee_academique a ON a.id_annee = es.id_annee
                    GROUP BY a.libelle
                    ORDER BY a.libelle
                """)
                result["etudiants_par_annee"] = cur.fetchall()
            except Exception:
                result["etudiants_par_annee"] = []

            # Sociétés par année
            try:
                cur.execute("""
                    SELECT a.libelle AS annee, COUNT(DISTINCT ss.id_societe) AS total
                    FROM societe_source ss
                    LEFT JOIN annee_academique a ON a.id_annee = ss.id_annee
                    GROUP BY a.libelle
                    ORDER BY a.libelle
                """)
                result["societes_par_annee"] = cur.fetchall()
            except Exception:
                result["societes_par_annee"] = []

        conn.close()
        return jsonify({"success": True, "data": result})

    except pymysql.OperationalError as e:
        return jsonify({
            "success": False,
            "message": f"Impossible de se connecter à MySQL : {e}",
        }), 503
    except Exception as exc:
        return jsonify({"success": False, "message": f"Erreur d'analyse : {exc}"}), 500


@app.route("/api/debug")
def debug_sql():
    try:
        conn = get_mysql_connection()
        res = {}
        with conn.cursor() as cur:
            cur.execute("SELECT id_stage, id_annee, code_sujet_source, societe_id_source FROM stage LIMIT 10")
            res['stage'] = cur.fetchall()
            cur.execute("SELECT id_annee, societe_id_source, id_societe FROM societe_source LIMIT 10")
            res['societe_source'] = cur.fetchall()
            
            cur.execute("""
                SELECT soc.nom AS societe, COUNT(st.id_stage) AS total_stages
                FROM stage st
                LEFT JOIN societe_source ss
                    ON ss.id_annee = st.id_annee
                   AND ss.societe_id_source = st.societe_id_source
                LEFT JOIN societe soc ON soc.id_societe = ss.id_societe
                WHERE soc.nom IS NOT NULL AND soc.nom != ''
                GROUP BY soc.nom
                ORDER BY total_stages DESC
                LIMIT 10
            """)
            res['top_societes'] = cur.fetchall()
        conn.close()
        return jsonify(res)
    except Exception as e:
        return str(e)

@app.route("/api/test-mysql")
def test_mysql():
    """Test MySQL connection."""
    try:
        conn = get_mysql_connection()
        conn.close()
        return jsonify({"success": True, "message": "Connexion MySQL réussie."})
    except Exception as exc:
        return jsonify({"success": False, "message": f"Échec de connexion : {exc}"})


if __name__ == "__main__":
    port = int(os.getenv("PORT", "5000"))
    debug = os.getenv("FLASK_DEBUG", "0") == "1"
    app.run(host="0.0.0.0", port=port, debug=debug)
