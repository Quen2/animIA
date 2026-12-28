## Décisions

1. **Règle métier testable** : `SummarizeArticleUseCase(AssistantGateway)` renvoie `null` sans
   résumé PubMed (aucun appel), sinon le résumé rédigé avec la consigne
   `AssistantPrompts.ARTICLE_SUMMARY`. Testé avec un faux `AssistantGateway`.
2. **Écran par-dessus le fil, pas une route de navigation** : l'article ouvert est un état du
   `ChatViewModel` (`openedArticle`). La conversation, la position du fil et le cache des résumés
   restent en mémoire, sans sérialiser l'article dans une route. `BackHandler` le ferme. La barre
   du bas reste visible.
3. **Cache** : `articleSummaries: Map<String, String>` dans l'état, vidé avec la conversation.
4. **Lien** : `Intent.ACTION_VIEW` dans un `try` ; `ActivityNotFoundException` ou lien vide →
   message.
5. Hors ticket : fond forêt et carrousel de la maquette derrière les cartes (US-32).
