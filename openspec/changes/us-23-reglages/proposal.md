## Why

L'onglet « Réglages » affiche encore « Bientôt ici… ». Après un refus de permission (caméra, micro),
l'utilisateur ne sait pas où la réactiver, et l'appli ne dit nulle part d'où viennent ses
informations (PubMed, Wikipédia, IA). US-23 du backlog. Le bouton « Revoir le tutoriel » viendra
avec l'onboarding (US-03).

## What Changes

- Écran « Réglages » (pas de maquette : même habillage que l'historique — fond forêt, titre blanc,
  cartes blanches).
- Carte « Autorisations » : appareil photo et micro, chacun avec son état (« Autorisé » /
  « Non autorisé ») et un bouton « Gérer » qui ouvre la page de l'appli dans les réglages du
  téléphone. L'état se met à jour au retour dans l'appli.
- Carte « À propos » : version, sources (PubMed, Wikipédia), IA (Groq, peut se tromper), modèles
  hors ligne (Google MediaPipe / YAMNet), polices (licence OFL), mention « projet étudiant ».

## Capabilities

### New Capabilities
- `reglages`: écran des réglages.

### Modified Capabilities
Aucune.

## Impact

Nouveau : `ui/settings/SettingsScreen.kt`. Modifié : `AnimIAApp.kt` (route Réglages).
