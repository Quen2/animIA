# US-47 — Verre dépoli façon iOS et décors pendant les jeux

## Pourquoi
Retours d'Ylian (30/12) :
- les décors vivants (US-46) doivent aussi être derrière les jeux, pas seulement sur l'accueil Kids Zone ;
- l'effet « verre » doit être amélioré sur toute l'appli, adulte comme enfant, avec le même rendu que sur iOS.
  Aujourd'hui les panneaux sont une couleur semi-transparente : on voit la photo derrière, mais nette,
  ce qui brouille la lecture et ne ressemble pas au verre dépoli d'iOS.

## Ce qui change
- **Vrai flou d'arrière-plan** (bibliothèque Haze 1.1.1, Apache 2.0) : chaque panneau floute la photo
  qui est derrière lui, avec une teinte de la couleur du thème, un léger grain et un filet lumineux
  plus clair en haut, comme les matériaux d'iOS.
- Un seul composant `Modifier.glass()` sert partout : cartes (réponse, articles, historique, réglages),
  pastilles, bulle de la chenille, indicateur d'état, barre de navigation, carte du jeu, onglets,
  carte Fun Fact et éléments des jeux.
- Le décor animé du jeu sélectionné est en fond de **toute** la Kids Zone : accueil, Quiz, Memory,
  Cherche et trouve.
- Android 11 et moins (pas de flou système) : le panneau garde une teinte plus couvrante, sans flou.

## Hors périmètre
- Pas de changement de mise en page ni de couleurs de thème.
