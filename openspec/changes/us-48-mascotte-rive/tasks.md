## 1. Composant
- [x] 1.1 `MascotMood` + fonctions de choix d'humeur testées
- [x] 1.2 `AnimatedMascot` : Rive si `mascot.riv` présent, sinon chenille animée en Compose ; fixe sans animations
- [x] 1.3 Dépendance Rive 9.13.0 et filtre d'architectures (arm64-v8a, x86_64)

## 2. Branchement
- [x] 2.1 Remplacer les 9 usages (accueil, réponse, tutoriel, Fun Fact, jeux, avatar)
- [x] 2.2 Brief Rive `docs/MASCOTTE-RIVE.md`

## 3. Vérification
- [x] 3.1 Tests JVM + tests d'interface
- [x] 3.2 Émulateur : humeurs visibles (accueil, chargement, jeux), animations supprimées

## Notes de réalisation
- Rive 9.13.0 (Kotlin 2.0.21, vue `RiveAnimationView` dans `AndroidView`). Fichier cherché par nom (`raw/mascot`) :
  l'appli compile et tourne sans lui.
- Animation de remplacement : une boucle par humeur (`poseAt`, pure et testée), pivot aux pieds ; saut au toucher.
- Humeurs branchées : accueil (selon l'état), réponse (PARLE) et messages d'échec (DESOLEE), tutoriel (SALUE),
  Fun Fact (PARLE), attente des jeux (REFLECHIT / DESOLEE), fins de partie (FETE / CONTENTE), avatar (REPOS).
- APK : 115 → 90,5 Mo grâce au filtre `arm64-v8a` + `x86_64`, malgré le moteur Rive.
- Vérifié dans l'émulateur : la chenille bouge (≈ 13 000 pixels changent en 1 s), fixe avec « Supprimer les
  animations » (0 pixel). 118 tests JVM et 9 tests d'interface OK.
