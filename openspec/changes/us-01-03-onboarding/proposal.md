## Why

À la première ouverture, l'appli tombe directement sur l'accueil sans expliquer ce qu'elle fait. La
maquette prévoit trois écrans d'introduction (« Intro - 4/5/6 ») où la chenille se présente dans des
bulles qui s'empilent, jusqu'au bouton « Débuter l'expérience ». Ce tutoriel ne doit s'afficher
qu'une fois, et pouvoir être revu depuis les Réglages. US-01 (écran de démarrage), US-02 (tutoriel)
et US-03 (vu une seule fois), regroupées car elles forment un seul parcours.

## What Changes

- Au premier lancement : écran d'introduction sur fond forêt, titre « AnimIA », chenille, et une
  bulle de la mascotte. « Suivant » ajoute la bulle suivante au-dessus (3 étapes), points de
  progression, « Passer » toujours visible. La dernière bulle porte « Débuter l'expérience ».
- Terminer ou passer enregistre « tutoriel vu » : les lancements suivants arrivent sur l'accueil.
- Réglages : nouvelle carte « Tutoriel » avec « Revoir le tutoriel ».
- La barre de navigation est cachée pendant le tutoriel.

## Capabilities

### New Capabilities
- `onboarding`: tutoriel d'introduction vu une seule fois.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : port `OnboardingStore`, `SharedPrefsOnboardingStore`, `ui/onboarding/OnboardingScreen.kt`,
`OnboardingFlow` (+ test). Modifiés : `AnimIAApp.kt`, `SettingsScreen.kt`, `AppContainer.kt`.
