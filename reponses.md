# MovieFinder — Réponses aux travaux pratiques

## Séance 3 — Navigation, cycle de vie et architecture

### Atelier 3.1 — Observer le cycle de vie

Les méthodes du cycle de vie sont appelées par Android selon les événements qui affectent l'activité.

| Action | Callbacks du cycle de vie |
|---|---|
| Lancement de l'application | onCreate() → onStart() → onResume() |
| Appui sur le bouton Home | onPause() → onStop() |
| Retour depuis les applications récentes | onRestart() → onStart() → onResume() |
| Appui sur le bouton Retour | onPause() → onStop() → onDestroy() |
| Rotation de l'écran | onPause() → onStop() → onDestroy() → onCreate() → onStart() → onResume() |

**Vérification :** le lancement de l'application a été vérifié dans Logcat avec les messages onCreate, onStart et onResume. La rotation a également été testée.

### Atelier 3.2 — ViewModel et LiveData

Le ViewModel conserve les données liées à l'interface lors d'un changement de configuration, notamment la rotation de l'écran.

Dans MovieFinder, MoviesViewModel contient la liste des films et applique le filtre de recherche. MainActivity observe les changements avec LiveData.

Le ViewModel ne conserve aucune référence vers une Activity, une View ou un Context d'activité.

**Résultat :** la recherche reste appliquée après la rotation de l'émulateur.

### Atelier 3.3 — Navigation et Intent explicite

Un Intent explicite permet de démarrer une activité précise.

Dans MovieFinder, un clic sur un film ouvre DetailActivity. Les données suivantes sont transmises avec des extras :
- Identifiant IMDb (imdbId).
- Titre du film.
- Année de sortie.

DetailActivity récupère ces données et affiche le titre et l'année.

### Atelier 3.4 — Barre d'outils et menu

Une MaterialToolbar est utilisée dans l'écran principal. Le menu contient une entrée permettant d'ouvrir FavoritesActivity.

### Atelier 3.5 — Favoris avec SharedPreferences

SharedPreferences permet de conserver des données simples sous forme de paires clé-valeur.

FavoritesStore enregistre les identifiants IMDb des films favoris. Il permet :
- D'ajouter un film aux favoris.
- De retirer un film des favoris.
- De consulter la liste des identifiants enregistrés.

FavoritesActivity affiche les films favoris et actualise la liste dans onResume().

**Résultat :** l'ajout et le retrait des favoris ont été testés avec succès.

### Atelier 3.6 — Partage avec Intent implicite

Un Intent implicite décrit une action sans désigner directement une activité précise.

MovieFinder utilise Intent.ACTION_SEND avec le type text/plain pour partager le titre et l'année d'un film.

Le sélecteur de partage Android s'ouvre avec le message suivant pour Inception :

« Je te conseille le film Inception (2010). »

**Résultat :** le partage a été testé avec succès sur l'émulateur.