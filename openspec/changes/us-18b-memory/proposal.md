## Why

US-18b demande un deuxième jeu : un Memory des animaux, pour apprendre à associer un animal à son
nom. Avec deux jeux, JOUER doit ouvrir un menu (la partie « menu » de US-18).

## What Changes

- JOUER ouvre le menu des jeux : « Reconnais l'animal » et « Memory des animaux », chacun avec une
  carte et une phrase d'explication.
- Memory : 12 cartes face cachée (6 animaux) ; chaque animal a une carte photo et une carte nom.
  L'enfant retourne deux cartes : si la photo et le nom vont ensemble, elles restent visibles ;
  sinon elles se recachent après une seconde.
- Compteur d'essais ; à la fin : « Bravo, tu as trouvé les 6 paires en <n> essais ! », « Rejouer »
  et « Retour ».
- Chargement des photos et absence de réseau gérés comme dans le quiz (code partagé).

## Capabilities

### New Capabilities
- `kids-memory`: menu des jeux et Memory des animaux.

### Modified Capabilities
Aucune (le quiz garde son comportement ; seule son entrée passe par le menu).

## Impact

Nouveaux : `domain/usecase/MemoryGame.kt` (+ test), `domain/usecase/PickAnimalsWithPhotosUseCase.kt`
(partagé avec le quiz), `ui/kidszone/memory/`, `ui/kidszone/GamesMenu.kt`. Modifiés :
`QuizViewModel` (utilise le code partagé), `AnimIAApp` (menu).
