## Why

Ylian veut un design nettement amélioré, inspiré d'Agroverde (Dribbble) : fond nature sombre, grands
titres blancs, boutons pilule blancs avec flèche ↗, surfaces sombres. US-33 et US-34 ont passé
l'accueil, le chat, l'historique, les articles et les réglages à ce style. Le **tutoriel** est resté
sur l'ancienne forêt vert clair avec des bulles vert pâle : c'est le premier écran vu et il jure avec
le reste.

## What Changes

- **Tutoriel au style sombre** : fond forêt assombri (le même que l'accueil), grand titre blanc par
  étape, bulles sombres à texte clair, indicateur d'étape « 1 / 3 » en pilule, bouton pilule blanc
  « Suivant ↗ » puis « Débuter l'expérience ↗ ». « AnimIA » devient un petit logotype discret.
- **Zones de toucher** : un test vérifie que les boutons du tutoriel font au moins 48 dp.

## Capabilities

### New Capabilities
- `visual-polish`: style sombre du tutoriel et zones de toucher.

## Impact

`OnboardingScreen`, `DialogBubble` (variante `NIGHT`), `OnboardingScreenTest`.
