# Application AP GSB — Praticiens

Application Android (Java) de consultation des praticiens du laboratoire **GSB** (Galaxy Swiss Bourdin), avec mode **connecté** (services web REST/JSON) et mode **déconnecté** (base SQLite locale). Projet **BTS SIO 2e année** réalisé en groupe.

## Architecture

```
┌──────────────────────┐         ┌──────────────────────────┐
│  Android app         │ ◀────▶  │  API PHP (apache + PDO)  │
│  Java + Retrofit     │  REST   │  /api/lesdepartements    │
│  Pattern MVC         │  JSON   │  /api/lesmedecins_par_…  │
│  SQLite local        │         │                          │
└──────────────────────┘         └──────────┬───────────────┘
                                            │ SQL préparé
                                            ▼
                                  ┌──────────────────┐
                                  │   MariaDB        │
                                  │   PRATICIEN +    │
                                  │   DEPARTEMENT    │
                                  └──────────────────┘
```

## Ma contribution (Sacha Pedenon)

J'ai été en charge de **l'API PHP côté serveur** et de **l'écran de consultation en mode connecté** :

### Côté serveur (api-php/)
- `fonctions.php` — connexion PDO mutualisée
- `lesdepartements.php` — endpoint GET retournant la liste des départements en JSON
- `lesmedecins_par_depart.php` — endpoint GET (paramètre `libelledepartement`) retournant les praticiens du département, avec jointure `PRATICIEN`/`DEPARTEMENT` et requête **préparée** (`bindValue`, `PDO::PARAM_STR`) pour éviter les injections SQL

### Côté Android (android/app/...)
- `controleur/consultationMedecin.java` — activité de consultation en mode connecté :
  - charge la liste des départements via Retrofit dans un `Spinner`
  - sur sélection, charge les médecins du département choisi dans une `ListView`
  - clic sur un médecin → ouvre `DetailPraticienActivity` avec les infos passées par `Intent.putExtra`
  - gère les cas vides (aucun praticien dans le département) et erreurs de connexion

Le reste de l'application (mode déconnecté SQLite, MainActivity, écrans de mise à jour, sélection praticien…) a été développé par les autres membres du groupe.

## Stack

- **Android** : Java, Retrofit 2 + Gson, SQLite (SQLiteOpenHelper), pattern MVC (modele/controleur/utilitaire)
- **Backend** : PHP 8 + PDO (MySQL/MariaDB), réponses JSON
- **API** : REST sur HTTP (GET/POST + paramètres)

## Installation

### Backend PHP
```bash
cp api-php/fonctions.dist.php api-php/fonctions.php
# Editer fonctions.php avec tes credentials BD
# Deployer les .php sur ton serveur web avec PHP + extension pdo_mysql
```

### Android
```bash
# Ouvrir android/ avec Android Studio
# Adapter baseUrl dans :
#   - app/src/main/java/sio/joel/application_ap_gsb/controleur/consultationMedecin.java
#   - app/src/main/java/sio/joel/application_ap_gsb/utilitaire/ApiClient.java
# (remplacer http://api.example.com par l'URL de ton serveur)
# Build & Run
```

## Auteurs

Projet de groupe, BTS SIO 2e année :
- **Sacha Pedenon** (api PHP + mode connecté) — [github.com/SachaProject](https://github.com/SachaProject)
- Enzo Frère
- Mathis Delparte
- Maël Labrunie
