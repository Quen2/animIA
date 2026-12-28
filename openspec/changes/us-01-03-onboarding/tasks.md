- [x] 1.1 Port `OnboardingStore` + `SharedPrefsOnboardingStore` + branchement dans `AppContainer`.
- [x] 1.2 `OnboardingFlow` + tests.
- [x] 1.3 `OnboardingScreen` (forêt, titre, chenille, bulles empilées, points, Suivant, Passer, Débuter).
- [x] 1.4 `AnimIAApp` : tutoriel au premier lancement, sans barre ; « Revoir le tutoriel » dans les Réglages.
- [x] 1.5 Build + tests ; émulateur : premier lancement, Suivant ×2, Débuter, relance → accueil ; Réglages → Revoir.

## Notes de réalisation (2026-12-28)
- Émulateur, données effacées : tutoriel à l'ouverture (bulle 1, « Étape 1 sur 3 » lu par
  TalkBack) ; Suivant ×2 → trois bulles empilées, la plus récente en haut, « Débuter
  l'expérience » ; Débuter → accueil ; appli tuée et relancée → accueil direct. Réglages →
  « Revoir le tutoriel » → étape 1 ; « Passer » → onglet Accueil. 31 tests OK (3 nouveaux).
- Figma inaccessible pendant ce ticket (quota de l'offre gratuite atteint) : la mise en page suit
  la structure des écrans « Intro - 4/5/6 » relevée plus tôt (positions des bulles, titre,
  chenille). Les poses de la chenille diffèrent d'un écran à l'autre dans la maquette ; une seule
  pose est exportée pour l'instant (US-32).
