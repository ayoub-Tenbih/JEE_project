# Déploiement EduForum sur Railway

## Prérequis

- Un compte [Railway](https://railway.app)
- Repo Git (GitHub/GitLab) avec le projet, ou Railway CLI

## Étapes

### 1. Créer un projet Railway

- Aller sur [railway.app](https://railway.app) → **New Project**
- Choisir **Deploy from GitHub repo** (ou **Empty project** puis lien du repo)

### 2. Configurer le service

- Railway détecte le **Dockerfile** et l’utilise pour le build et le run.
- Aucune commande de build à saisir : le Dockerfile fait `mvn package` puis lance Tomcat.
- Le **PORT** est fourni automatiquement par Railway au runtime.

### 3. Base de données (SQLite + volume)

Pour que les données survivent aux redéploiements :

1. Dans le service → **Variables** → ajouter :
   - **FORUM_DB_PATH** = `/data/forum.db`
2. Dans le service → **Volumes** → **Add Volume** :
   - Mount path : `/data`
   - Ainsi le fichier SQLite est stocké sur le volume persistant.

Sans volume, la base est en écriture dans le conteneur et sera perdue à chaque nouveau déploiement.

### 4. Domaine public

- **Settings** → **Networking** → **Generate Domain**
- Railway génère une URL du type `https://xxx.up.railway.app`

### 5. Déploiement

- À chaque push sur la branche suivie, Railway rebuild et redéploie.
- Ou avec la CLI : `railway up` (après `railway link`).

## Variables d’environnement (optionnel)

| Variable         | Description                          | Exemple          |
|------------------|--------------------------------------|------------------|
| **FORUM_DB_PATH** | Chemin du fichier SQLite (recommandé avec volume) | `/data/forum.db` |

## Build local (test du Docker)

```bash
docker build -t eduforum .
docker run -p 8080:8080 -e PORT=8080 -e FORUM_DB_PATH=/data/forum.db -v forum-data:/data eduforum
```

Puis ouvrir `http://localhost:8080`. Compte admin : `admin@forum.com` / `admin123`.

## Contexte de l’application

- L’app est déployée à la **racine** (ROOT.war) : pas de préfixe `/forum-app` en prod.
- Les redirections utilisent `request.getContextPath()`, donc elles restent correctes (ex. `/auth/login`, `/forum/home`).
