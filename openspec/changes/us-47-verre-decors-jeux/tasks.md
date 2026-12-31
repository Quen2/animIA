## 1. Verre
- [x] 1.1 Ajouter Haze 1.1.1 ; composant `Modifier.glass()` et hôte de fond flouté
- [x] 1.2 Consultation : fonds forêt en source ; cartes, pastilles, bulle, indicateur en verre
- [x] 1.3 Barre de navigation en verre au-dessus des pages
- [x] 1.4 Kids Zone : carte du jeu, onglets, pastille, Fun Fact et éléments des jeux en verre

## 2. Décor pendant les jeux
- [x] 2.1 Décor du jeu sélectionné en fond de tout l'onglet Kids (accueil et jeux)

## 3. Vérification
- [x] 3.1 Tests JVM + tests d'interface
- [x] 3.2 Émulateur : chaque écran, texte à 160 %, animations supprimées

## Notes de réalisation
- Haze 1.1.1 (seule version compatible Compose 1.7.5 / Kotlin 2.0.21) : `haze(state)` sur les fonds, `hazeChild` dans `Modifier.glass()`.
- Hôtes de flou : fond forêt (accueil, tutoriel, pages forêt), décor de l'onglet Kids, et toutes les pages pour la barre du bas.
- Détail d'article (page opaque) : `NoGlassBackdrop`, les cartes y restent teintées.
- Opacités : cartes adulte 0,55-0,6 ; carré du jeu 0,72 ; Fun Fact 0,62 ; panneau des jeux 0,55 ; barre 0,6 (adulte) / 0,72 (Kids).
- Vérifié dans l'émulateur : accueil, réponse, historique, réglages, Kids Zone, Quiz, Memory, Cherche et trouve, texte à 160 %.
  113 tests JVM et 9 tests d'interface OK.
