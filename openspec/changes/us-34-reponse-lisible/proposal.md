## Why

Retours d'Ylian sur téléphone (2026-12-29) : la réponse de la mascotte est trop longue et l'écran trop
chargé — elle devrait tenir sur l'écran ; les titres des articles PubMed sont en anglais et
techniques — il faut les traduire et les simplifier.

## What Changes

- **Écran de réponse** : en-tête compact (photo ronde, nom, nom latin), bulle de la mascotte, puis deux
  boutons pilule : « Plus de détails » et « Articles (N) ». Les articles ne sont plus empilés sous la
  réponse : ils s'ouvrent dans une page à part.
- **Réponse détaillée raccourcie** : 80 à 110 mots (au lieu de 8 à 15 phrases, ~330 mots), pour
  tenir sur l'écran avec l'en-tête.
- **Résumé d'article raccourci** : 60 mots au maximum.
- **Titres des articles** : traduits en français courant et simplifiés (15 mots au maximum) par l'IA,
  en un seul appel pour toute la liste. Le titre original reste visible en petit dans le détail. Si la
  traduction échoue, le titre original s'affiche.
- Style sombre de US-33 pour la page des articles et les cartes.

## Capabilities

### New Capabilities
- `readable-answer`: réponse compacte, articles à part, titres en français.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `TranslateTitlesUseCase` (+ test), `ArticlesPage`. Modifiés : `AssistantPrompts`
(détails, résumé, titres), `ChatUiState` (titres traduits), `ChatViewModel`, `ConversationContent`,
`AnswerCard`, `ArticleCard`, `ArticleDetailScreen`, `ChatScreen`, `AppContainer`.
