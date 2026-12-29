- [x] 1.1 Tests `LabeledAnswer` et `PubMedParser`.
- [x] 1.2 Tests `AskAssistantUseCase` et `LoadAnimalKnowledgeUseCase`.
- [x] 1.3 MockWebServer : Groq, PubMed, Wikipédia.
- [x] 1.4 `PhotoLoader` en interface ; tests `ChatViewModel`.
- [x] 1.5 Tests instrumentés Compose (tutoriel, menu des jeux, accueil Kids Zone).
- [x] 1.6 Tous les tests passent (JVM + émulateur) ; `docs/ARCHITECTURE.md` à jour.

## Notes de réalisation (2026-12-29)
- 83 tests JVM OK (22 nouveaux) ; 4 tests instrumentés OK sur l'émulateur (`am instrument`).
- `PhotoLoader` devenu interface (`AndroidPhotoLoader`) : le ViewModel du chat est testable sans
  `Context`.
- Mémoire de WSL (7,5 Go) : les APK de test sont compilés émulateur arrêté, puis lancés par `adb`
  sans Gradle, pour ne pas faire tourner les deux en même temps.
