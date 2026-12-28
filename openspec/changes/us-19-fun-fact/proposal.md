## Why

La bulle « FUN FACT » de la Kids Zone affiche un texte fixe. US-19 demande une anecdote rigolote et
adaptée aux enfants, renouvelée à chaque visite et au toucher. Décision d'équipe (PLAN.md) : les
anecdotes sont générées par l'IA, avec des garde-fous pour les enfants.

## What Changes

- À chaque ouverture de la Kids Zone, et à chaque toucher de la bulle, la chenille donne une
  anecdote sur un animal de la banque des jeux : « Le savais-tu ? … ».
- L'IA reçoit des consignes strictes : fait vrai et connu, une ou deux phrases courtes, vocabulaire
  d'enfant, rien d'effrayant ni de dangereux à imiter.
- Garde-fous dans le code : réponse vide, trop longue ou contenant un mot interdit (mort, sang,
  tuer…) → anecdote de secours écrite à la main. Sans réseau → anecdote de secours aussi.
- Pendant la recherche : « La chenille cherche une anecdote… ».

## Capabilities

### New Capabilities
- `fun-fact`: anecdotes animalières pour enfants.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `domain/usecase/GetFunFactUseCase.kt` (+ test), `domain/model/FunFacts.kt` (anecdotes de
secours), `ui/kidszone/KidsZoneViewModel.kt`. Modifiés : `AssistantPrompts`, `KidsZoneScreen`,
`AnimIAApp`.
