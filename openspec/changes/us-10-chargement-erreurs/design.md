## Décisions

1. **Traduction des erreurs** : fonction pure `userMessageFor(error, fallback)` et
   `isRetryable(error)` dans `ui/consultation/ErrorMessages.kt`. Elle parcourt la chaîne des causes
   (`cause`) pour trouver une `retrofit2.HttpException` ou une `java.io.IOException`. Testée sur la
   JVM avec de vraies exceptions Retrofit (`Response.error(401, …)`).
2. **Nouvel essai** : le ViewModel garde `retryAction: (() -> Unit)?`, posé par `fail(...)` quand
   l'erreur s'y prête ; `retry()` l'exécute et l'efface. L'état expose `canRetry`. Relancer
   `runChat()` ne rajoute pas la question : elle est déjà dans le fil.
3. **Affichage** : snackbar Material avec action « Réessayer » (durée longue), au-dessus de la barre
   de navigation. Pas d'écran d'erreur plein écran : la conversation reste visible.
4. **Aucun article** : condition « statut au repos + une réponse affichée + liste vide ».
