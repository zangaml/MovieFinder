# MovieFinder

Application Android développée en Java dans le cadre du TP Android.

## Présentation

MovieFinder permet de rechercher des films grâce à l'API OMDb, de consulter leurs informations et de gérer une liste de favoris.

## Fonctionnalités

- Recherche de films par titre.
- Affichage des affiches.
- Consultation des détails d'un film.
- Ajout et suppression des favoris.
- Conservation des favoris avec Room.
- Gestion des erreurs réseau.
- Interface adaptée aux rotations.

## Technologies

- Java 17
- Android SDK
- AndroidX
- Retrofit
- Gson
- Glide
- Room
- JUnit
- Espresso
- API OMDb

## Configuration

1. Obtenir une clé API sur https://www.omdbapi.com/apikey.aspx.
2. Ouvrir le fichier local.properties à la racine du projet.
3. Ajouter la propriété OMDB_API_KEY avec ta clé personnelle.
4. Synchroniser Gradle et lancer l'application.

Ne publiez jamais votre clé API sur GitHub.

## Architecture

- model : modèles de données.
- data : base de données Room et repository.
- network : communication avec OMDb.
- adapter : affichage des films.
- viewmodel : gestion des données de l'interface.
- util : fonctions utilitaires.

## Tests

Les tests unitaires vérifient le formatage des données et le parsing JSON.

Les tests instrumentés Espresso vérifient la saisie et l'interaction avec le bouton de recherche.

Pour exécuter les tests unitaires :

    .\gradlew.bat testDebugUnitTest

Pour exécuter les tests instrumentés :

    .\gradlew.bat connectedDebugAndroidTest

## Compilation

    .\gradlew.bat assembleDebug

## Version

1.0

## Auteur

Zanga Étienne Diarra

GitHub : https://github.com/zangaml