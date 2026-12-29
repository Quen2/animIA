- [x] 1.1 `ErrorMessages.kt` + tests (401, 403, 429, 500, IOException, cause enveloppée, autre).
- [x] 1.2 `canRetry` + `retryAction` / `retry()` dans le ViewModel ; messages traduits dans tous les `catch`.
- [x] 1.3 Snackbar avec « Réessayer » dans `ChatScreen`.
- [x] 1.4 Message « aucun article » dans le fil.
- [x] 1.5 Build + tests ; émulateur : mode avion → message + Réessayer → réponse.

## Notes de réalisation (2026-12-28)
- Émulateur, mode avion : « Pas de connexion internet… » + « Réessayer » ; réseau rétabli,
  « Réessayer » → réponse sur le loup, sans doublon de la question ; « Aucun article scientifique
  trouvé pour cet animal. » affiché. 5 tests `ErrorMessagesTest` ; 21 tests au total.
- Bug trouvé en testant : effacer l'erreur avant d'afficher le message annulait l'affichage
  (la clé du `LaunchedEffect` changeait). Corrigé : on efface après.
- Limite : « Réessayer » relance la réponse de l'IA, pas la recherche d'articles ni l'extraction du
  nom de l'animal faites hors ligne (le titre reste la question brute). À traiter avec US-32.
