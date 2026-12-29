## Why

US-32 regroupe la finition visuelle notée au fil des tickets. Une partie ne dépend pas de Figma et
peut être faite maintenant ; la comparaison écran par écran avec la maquette et les illustrations des
décors attendent le retour de l'accès Figma (quota d'export épuisé) : ce sera la partie 2.

## What Changes

- **Nom en français** pour une question écrite (« Renard roux » au lieu de « red fox ») ; le nom
  anglais reste utilisé pour chercher les articles.
- **Images allégées** : miniature Wikipédia de 960 px au lieu de l'image originale (souvent plusieurs
  Mo) ; chargement plus rapide, moins de données.
- **Bouton JOUER lisible** : texte prune sur fond corail (contraste ≥ 4,5:1) au lieu de blanc (≈ 2:1).
- **Transitions** : fondu entre les onglets.
- **Clavier** : à l'ouverture du clavier, le fil défile jusqu'au dernier message.

Hors périmètre (partie 2) : comparaison avec la maquette, échelle d'espacements unique, décors Figma.

## Capabilities

### New Capabilities
- `finition`: finition visuelle et confort (partie 1).

### Modified Capabilities
Aucune.

## Impact

`AnimalNames`, `LlmAnimalNameExtractor`, `FindQuestionSubjectUseCase` (+ test),
`WikipediaEncyclopediaRepository` (+ test), `KidsButton`, `AnimIAApp`, `ConversationContent`.
