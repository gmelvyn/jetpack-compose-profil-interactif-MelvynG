# Profil développeur interactif

Ce portfolio Android en Jetpack Compose présente le profil de Melvyn G., étudiant à l’ESGI. La liste des projets se filtre au fur et à mesure de la saisie par titre, technologie ou description. On peut ajouter ou retirer des favoris, afficher uniquement les favoris et consulter le nombre de résultats. Les coordonnées sont repliables et l’adresse e-mail peut être copiée.

## États de l’écran

- `searchQuery` contient le texte saisi. La recherche ignore la casse et les accents.
- `showOnlyFavorites` indique si le filtre « Favoris uniquement » est actif.
- `favoriteProjectIds` contient les identifiants des projets marqués avec l’étoile.
- `visibleProjects` contient les projets qui correspondent à la recherche et au filtre. Le compteur affiche la taille de cette liste.

Les projets sont définis en Kotlin. Les favoris et la recherche restent en mémoire pendant l’utilisation de l’écran.

## État local

J’ai conservé l’ouverture de la section Contact dans `ContactCard`. Cette information concerne uniquement l’affichage des coordonnées. `rememberSaveable` permet de retrouver la section ouverte après une rotation ou un changement de thème qui recrée l’activité.

## State hoisting

`DeveloperProfileScreen` est stateless pour l’état principal. Il reçoit un `ProfileUiState` et les callbacks associés. Lorsqu’on touche une étoile, par exemple, l’écran transmet l’identifiant du projet au callback et affiche ensuite le nouvel état reçu.

## Rôle du ViewModel

`ProfileViewModel` traite les changements de recherche, de filtre et de favoris. Il recalcule les projets visibles à chaque action et publie un état qui contient à la fois les critères et leur résultat.

## Mise à jour avec StateFlow

Le `MutableStateFlow` est privé dans le ViewModel. `ProfileContainer` observe le `StateFlow` public avec `collectAsStateWithLifecycle()`. Quand le ViewModel publie un nouvel état, Compose met à jour les composants concernés, par exemple la liste et le compteur.

## Organisation du code

- [`DeveloperProfile.kt`](app/src/main/java/fr/esgi/profilcompose/DeveloperProfile.kt) définit la fiche et les projets locaux avec leurs identifiants et technologies.
- [`ProfileUiState.kt`](app/src/main/java/fr/esgi/profilcompose/ProfileUiState.kt) regroupe l’état principal.
- [`ProfileViewModel.kt`](app/src/main/java/fr/esgi/profilcompose/ProfileViewModel.kt) applique les actions et publie le résultat.
- [`ProfileContainer.kt`](app/src/main/java/fr/esgi/profilcompose/ProfileContainer.kt) relie le ViewModel à l’écran et transmet ses fonctions comme callbacks.
- [`DeveloperProfileScreen.kt`](app/src/main/java/fr/esgi/profilcompose/DeveloperProfileScreen.kt) affiche le profil et contient les composables `ProjectCard` et `ContactCard`. Les deux previews appellent directement l’écran avec des états distincts, en mode clair pour tous les projets et en mode sombre pour la recherche dans les favoris.

## Captures d’écran

| Tous les projets en mode clair | Recherche dans les favoris en mode sombre |
| --- | --- |
| <img src="docs/profil-clair.png" alt="Le profil et ses deux projets, avec le champ de recherche vide" width="320"> | <img src="docs/profil-sombre.png" alt="La recherche Material 3 avec le filtre Favoris uniquement et un résultat" width="320"> |

## Lancer le projet

Ouvrir le projet dans Android Studio avec le SDK Android 37, puis lancer le module `app` sur un émulateur ou un appareil Android compatible. Depuis PowerShell, le wrapper Gradle permet de compiler le projet et de lancer le lint.

```powershell
.\gradlew.bat :app:assembleDebug :app:lintDebug
```
