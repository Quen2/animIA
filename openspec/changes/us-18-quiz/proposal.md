## Why

JOUER n'ouvre encore aucun jeu. Le plan prévoit une banque d'animaux commune à tous les jeux
(US-18-0), le lancement du jeu depuis JOUER (US-18) et un premier jeu, le quiz « Reconnais
l'animal » (US-18a) : une photo, trois noms, un score à la fin.

## What Changes

- Banque de 18 animaux connus des enfants (nom français, nom latin, milieu : forêt, neige, savane),
  partagée par les jeux.
- JOUER lance le quiz : 5 questions ; chaque question montre la photo d'un animal (Wikipédia) et 3
  noms à choisir. Bonne réponse : « Bravo ! » en vert ; mauvaise : « Raté, c'était le renard roux ».
  « Question suivante » après chaque réponse.
- Fin de partie : « 4 bonnes réponses sur 5 », un mot d'encouragement, « Rejouer » et « Retour ».
- Pendant le chargement des photos : la chenille et « Je prépare les questions… ». Sans réseau :
  message clair et « Réessayer ».
- Retour pendant la partie ramène à l'accueil Kids Zone.

## Capabilities

### New Capabilities
- `kids-quiz`: banque d'animaux et quiz « Reconnais l'animal ».

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `domain/model/KidsAnimal.kt` (banque), `domain/usecase/QuizGame.kt` (+ test),
`ui/kidszone/quiz/QuizViewModel.kt`, `QuizScreen.kt`. Modifié : `AnimIAApp.kt` (JOUER).
