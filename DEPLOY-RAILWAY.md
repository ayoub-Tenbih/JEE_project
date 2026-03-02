# Déploiement sur Railway – EduForum

Ce projet est prêt pour un déploiement sur [Railway](https://railway.app) via **Docker** (Tomcat 10 + WAR).

## Fichiers ajoutés pour Railway

| Fichier | Rôle |
|--------|------|
| `Dockerfile` | Build Maven du WAR puis image Tomcat 10 avec l’app déployée à la racine (`/`) |
| `docker-entrypoint.sh` | Démarrage Tomcat en écoutant sur le `PORT` fourni par Railway |
| `.dockerignore` | Réduit le contexte Docker (exclut `target/`, `.idea/`, etc.) |
| `railway.toml` | Config Railway : builder Dockerfile, optionnel healthcheck |

## Étapes de déploiement

1. **Créer un projet sur Railway**  
   [railway.app](https://railway.app) → New Project.

2. **Déployer depuis le dépôt Git**  
   - Deploy from GitHub repo (ou CLI `railway up`).  
   - Railway détecte le `Dockerfile` à la racine et lance un build Docker.

3. **Variables d’environnement (optionnel)**  
   Dans le dashboard Railway → ton service → **Variables** :
   - `FORUM_DB_PATH` = `/data/forum.db` (recommandé si tu montes un volume, voir ci‑dessous).

4. **Persistance de la base SQLite (recommandé)**  
   Le disque du conteneur est éphémère. Pour garder la base :
   - Dans Railway → ton service → **Settings** → **Volumes**.
   - Créer un volume et le monter au chemin : **`/data`**.
   - La base sera alors dans `/data/forum.db` (valeur par défaut dans le Dockerfile).  
   Si tu utilises un autre chemin, définis `FORUM_DB_PATH` en conséquence.

5. **Accès à l’app**  
   Railway génère une URL publique (ex. `https://xxx.up.railway.app`). L’app est servie à la **racine** (`/`).

## Comportement technique

- **Port** : Railway définit la variable `PORT`. `docker-entrypoint.sh` adapte la config Tomcat pour écouter sur ce port.
- **Base de données** : SQLite, chemin par défaut dans l’image `/data/forum.db`, surchargeable via `FORUM_DB_PATH`.
- **Compte admin** : après premier déploiement, le listener `DbInitListener` crée le schéma et l’utilisateur `admin` / mot de passe `admin123`. À changer en production.

## Build local (test du Docker)

```bash
docker build -t forum-app .
docker run -p 8080:8080 -e PORT=8080 forum-app
```

Puis ouvrir http://localhost:8080 .
