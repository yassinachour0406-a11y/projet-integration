# Gestion Stages ETL — Flask + Talend

Application web Flask pour fusionner des bases Microsoft Access, lancer un job Talend et analyser les données dans MySQL.

## Important avant publication

Les dossiers `uploads/`, `outputs/` et `rapports/` ne sont pas versionnés. Les fichiers `.accdb`, `.mdb` et `.accde` sont ignorés pour éviter un dépôt GitHub très lourd.

Les identifiants MySQL doivent être fournis par variables d'environnement. Ne mettez jamais de mot de passe réel dans GitHub.

## Exécution locale sous Windows

Prérequis :

- Python 3.11+ recommandé
- Java (pour le job Talend)
- MySQL
- Microsoft Access Database Engine / pilote ODBC Access compatible avec `.accdb`

Installation :

```bash
python -m venv .venv
.venv\Scripts\activate
pip install -r requirements.txt
python app.py
```

Ouvrir ensuite `http://127.0.0.1:5000`.

## Variables d'environnement

Copiez `.env.example` comme référence et configurez :

- `SECRET_KEY`
- `MYSQL_HOST`
- `MYSQL_PORT`
- `MYSQL_DATABASE`
- `MYSQL_USER`
- `MYSQL_PASSWORD`

## GitHub

```bash
git init
git add .
git commit -m "Initial project"
git branch -M main
git remote add origin https://github.com/VOTRE-UTILISATEUR/VOTRE-DEPOT.git
git push -u origin main
```

## Hébergement

Le projet actuel utilise `pyodbc` avec le pilote `Microsoft Access Driver (*.mdb, *.accdb)`. Ce pilote est une dépendance Windows. Un hébergement Linux classique ne pourra donc pas exécuter toutes les fonctions de fusion Access sans refactorisation.

Pour une démonstration rapide, exécutez le projet sur votre PC Windows puis exposez `http://localhost:5000` avec un tunnel HTTPS (par exemple Cloudflare Tunnel). Pour un hébergement permanent sans garder votre PC allumé, utilisez un serveur Windows configuré avec Python, Java, le pilote Access et MySQL, ou refactorisez la couche Access pour une solution compatible Linux.
