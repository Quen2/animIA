## Why

Retours d'Ylian sur téléphone (2026-12-29) : dans les jeux, certaines photos ne sont pas claires, et
le Memory n'a qu'une photo et un texte par paire (« c'est pas fou »).

Relevé des photos Wikipédia actuelles des 18 animaux : l'autruche est une carte de répartition (fr),
la girafe est cachée par des feuilles, le sanglier est minuscule dans la forêt, le phoque est en
groupe flou, l'éléphant et le cerf sont petits dans le cadre.

## What Changes

- **Photos choisies à la main** pour les 18 animaux de la Kids Zone : une photo Wikimedia Commons
  nette, animal entier et bien visible, en 960 px. Wikipédia ne sert plus que de secours si une
  photo choisie ne charge pas.
- **Memory : deux photos identiques par paire.** Le nom de l'animal s'affiche sous la photo quand la
  paire est trouvée.

## Capabilities

### New Capabilities
- `kids-photos`: photos des animaux de la Kids Zone et paires du Memory.

## Impact

`KidsAnimal` (champ `photoUrl`), `KidsPhotos` (photo choisie puis secours Wikipédia), les trois
appels Kids à `findImage`, `MemoryGame.start`, `MemoryCard`, `MemoryScreen`, `MemoryGameTest`.
