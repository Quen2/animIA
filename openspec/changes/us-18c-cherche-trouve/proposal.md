## Why

US-18c (si le temps le permet) : un troisième jeu, « Cherche et trouve », où l'enfant retrouve
l'animal demandé dans un décor. Il réutilise les décors et les médaillons de US-20 / US-21.

## What Changes

- Troisième jeu dans le menu : « Cherche et trouve ».
- Un décor au hasard (forêt, neige ou savane) avec les 6 animaux de ce milieu.
- La consigne « Trouve le zèbre » est affichée et prononcée. Bon animal : « Bravo ! », il rebondit,
  consigne suivante. Mauvais animal : « Non, c'est l'autruche. Cherche encore ! », il tremble.
- 5 animaux à trouver ; fin : « Tu as trouvé les 5 animaux en <n> essais ! », « Rejouer », « Retour ».
- Sans réseau : les initiales remplacent les photos, le jeu reste jouable (le nom est dans la consigne).

## Capabilities

### New Capabilities
- `kids-seek`: jeu « Cherche et trouve ».

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `domain/usecase/SeekGame.kt` (+ test), `ui/kidszone/seek/`. Modifiés : `KidsScenes`
(6 places), `DecorScene` (médaillon réutilisable), `GamesMenu`, `KidsZoneTab`.
