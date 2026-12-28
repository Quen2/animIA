## Décisions

1. **Photo + nom** plutôt que deux photos identiques : l'enfant apprend le nom de l'animal, et une
   seule photo par animal suffit (6 recherches Wikipédia au lieu de 12).
2. **Règle pure** : `MemoryGame` (immuable) — `flip(index)`, `hideMismatch()`, `isOver`, `tries`.
   Pendant une mauvaise paire (`mismatch`), `flip` ne fait rien ; le ViewModel attend 1 s puis
   appelle `hideMismatch()`. Testé sur la JVM.
3. **Code partagé** : `PickAnimalsWithPhotosUseCase(encyclopedia)` cherche les photos de candidats
   en parallèle et garde les N premiers qui en ont une. Le quiz l'utilise aussi (suppression du
   code dupliqué dans `QuizViewModel`).
4. **Menu** : état local `KidsDestination` (accueil, menu, quiz, memory) dans l'onglet Kids Zone,
   comme le quiz ; Retour remonte d'un niveau.
5. Grille 3 colonnes × 4 lignes, cartes carrées ; dos de carte en ardoise avec un « ? ».
