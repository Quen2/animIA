## Décisions

1. **Faux adaptateurs écrits à la main**, comme pour les tests existants (pas de Mockito) : ports
   implémentés par de petites classes dans les tests.
2. **MockWebServer** (`okhttp3:mockwebserver`, même version qu'OkHttp 4.12) pour les adaptateurs :
   les vrais clients Retrofit (`RetrofitFactory.create`) pointent sur le serveur local.
3. **PhotoLoader** : interface `PhotoLoader` + `AndroidPhotoLoader(context)`. Inversion de
   dépendance (D de SOLID) : le ViewModel ne dépend plus d'une classe qui demande un `Context`.
4. **ViewModel** : `Dispatchers.setMain(StandardTestDispatcher)` et `advanceUntilIdle()`.
5. **Tests instrumentés** : `createComposeRule()` sur des écrans sans ViewModel (`OnboardingScreen`,
   `GamesMenu`, `KidsZoneScreen`) pour ne dépendre ni du réseau ni de l'IA. Lancement :
   `./gradlew connectedDebugAndroidTest` avec un émulateur ou un téléphone branché.
