## Why

L'onglet Kids Zone (globe) affiche encore « Bientôt ici… ». La maquette (« Kids zone ») prévoit un
écran aux couleurs Kids : titre « KIDS ZONE », aperçu du jeu, gros bouton JOUER, bulle « FUN FACT »,
et un décor illustré. Les icônes de la barre d'état restent foncées sur le fond prune et se lisent
mal (relevé en US-22). US-16 (accès) et US-17 (accueil Kids Zone).

## What Changes

- Écran d'accueil Kids Zone : fond prune, titre « KIDS ZONE », carte d'aperçu « Quiz des animaux »
  avec la chenille, bouton JOUER, bulle « FUN FACT ».
- JOUER et la bulle sont branchés sur des actions fournies par l'appelant : jusqu'aux tickets des
  jeux (US-18) et du Fun Fact (US-19), JOUER affiche « Les jeux arrivent bientôt ! » dans la bulle.
- Barre d'état à icônes claires dans la Kids Zone, foncées ailleurs.
- **Hors ticket** : le décor illustré (arbre, fleurs, flocons, animaux) — les illustrations sont
  dans Figma, à exporter (quota Figma atteint au moment du ticket) ; il viendra avec US-20.

## Capabilities

### New Capabilities
- `kids-zone`: accueil de la Kids Zone.

### Modified Capabilities
Aucune.

## Impact

Nouveau : `ui/kidszone/KidsZoneScreen.kt`. Modifiés : `AnimIAApp.kt` (route, barre d'état).
