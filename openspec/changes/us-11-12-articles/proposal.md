## Why

Toucher une carte article ouvre directement PubMed dans le navigateur : la page est en anglais,
technique, et l'utilisateur quitte l'appli. Décision d'équipe (PLAN.md) : le détail d'un article est
un écran de l'appli, avec un résumé rédigé par l'IA en français simple et un lien vers l'article
complet. US-11 (liste) et US-12 (détail) du backlog ; la liste, son chargement et l'état « aucun
article » existent déjà (US-10).

## What Changes

- Toucher une carte ouvre l'écran « Article » : photo de l'animal, titre original, auteurs, revue et
  année, puis « Résumé en français » rédigé par l'IA à partir du résumé PubMed.
- Pendant la rédaction, un indicateur « La chenille lit l'article… » ; sans résumé PubMed, le texte
  « Cet article n'a pas de résumé disponible. » (aucun appel à l'IA).
- Bouton « Lire l'article complet » : ouvre PubMed ; s'il n'y a pas de lien ou pas de navigateur,
  message « Le lien de cet article n'est pas disponible. »
- Retour (geste ou flèche) ramène au fil, à la même position. Les résumés déjà faits sont gardés
  pendant la consultation.

## Capabilities

### New Capabilities
- `consultation-articles`: liste des articles et écran de détail.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `domain/usecase/SummarizeArticleUseCase.kt` (+ test), `AssistantPrompts` (consigne),
`ui/consultation/article/ArticleDetailScreen.kt`. Modifiés : `ArticleCard` (paramètre `onClick`),
`ChatState`, `ChatViewModel`, `ChatScreen`, `ConversationContent`, `AppContainer`.
