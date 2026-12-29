## Décisions

1. **Jeu sélectionné hissé dans `AnimIAApp`** (`rememberSaveable`) : la Kids Zone et la barre de
   navigation lisent le même jeu, donc la barre change de thème avec la page.
2. **Palettes** : trois `AnimIAColors` Kids (`KidsForest`, `KidsSnow`, `KidsSavanna`) qui ne changent
   que les rôles de couleur ; les polices et composants restent ceux de l'univers Kids.
   `KidsGameTheme(game)` anime chaque couleur (`animateColorAsState`, 450 ms) puis la fournit.
3. **Carré** : rangée d'onglets en « languettes » (coins hauts arrondis), l'onglet actif a la couleur
   du carré et s'y fond ; corps = `DecorScene` du milieu du jeu (sans flèches) dans un
   `AnimatedContent` qui glisse selon le sens du changement ; titre et règle du jeu en bas du carré.
4. **Sur un écran** : colonne sans défilement, carré en `weight(1f)` ; les positions des animaux sont
   relatives à la taille du carré (déjà le cas), donc tout s'adapte à la hauteur.
5. **Jeux** : `GamePage` sans `verticalScroll`, contenu en `weight` ; Memory : taille des cartes
   calculée pour 4 rangées dans la hauteur disponible ; Quiz : photo en `weight(1f)`.
6. **Animations coupées** via `rememberAnimationsEnabled()` (US-17b).
