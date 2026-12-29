## Why

US-20 : l'enfant veut explorer plusieurs décors (forêt, neige, savane), chacun avec ses animaux.
US-21 : toucher un animal du décor affiche son nom et le fait entendre. Les deux forment le décor
interactif de l'accueil Kids Zone (écrans Figma « Kids zone », « Neige », savane).

## What Changes

- L'accueil Kids Zone montre un décor à la place de la carte « Quiz des animaux » : 3 animaux du
  milieu posés dans la scène, le nom du milieu (« La forêt », « La neige », « La savane »).
- Flèches gauche / droite et glissement du doigt pour passer d'un décor à l'autre (en boucle).
- Toucher un animal : il rebondit, une bulle affiche son nom (« Le renard roux ») et l'appli le
  prononce à voix haute (synthèse vocale française du téléphone).
- **Décor provisoire** : ciel et sol en dégradé aux couleurs de la charte, animaux en médaillons
  photo (Wikipédia). Les illustrations Figma (`Kidszone - assets`) remplaceront ce fond sans changer
  le reste : le quota d'export Figma est épuisé.
- Le cri de l'animal n'est pas joué (aucun fichier son libre dans l'appli) : noté pour plus tard.

## Capabilities

### New Capabilities
- `kids-decors`: décors explorables et animaux interactifs.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `domain/model/KidsScenes.kt`, port `Speaker` + adaptateur `AndroidTextToSpeechSpeaker`,
`ui/kidszone/decor/` (scène, médaillon, ViewModel). Modifiés : `KidsZoneScreen`, `KidsZoneTab`,
`AppContainer`.
