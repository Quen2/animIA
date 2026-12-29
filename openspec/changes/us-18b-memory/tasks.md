- [x] 1.1 `PickAnimalsWithPhotosUseCase` + tests ; `QuizViewModel` l'utilise.
- [x] 1.2 `MemoryGame` + tests (12 cartes, bonne paire, mauvaise paire bloquante, essais, fin).
- [x] 1.3 `MemoryViewModel` + `MemoryScreen` (grille, dos de carte, fin, TalkBack).
- [x] 1.4 Menu des jeux ; JOUER → menu ; Retour remonte d'un niveau.
- [x] 1.5 Build + tests ; émulateur : menu, partie complète, mauvaise paire, rejouer, retour.

## Notes de réalisation (2026-12-29)
- Émulateur : JOUER → menu → Memory → 12 cartes « ? » ; mauvaise paire recachée après 1 s (compteur
  d'essais +1) ; paires trouvées en vert ; partie gagnée → « Bravo, tu as trouvé les 6 paires en 10
  essais ! » ; Rejouer → nouvelle grille ; Retour → menu, puis accueil Kids Zone. 49 tests OK (7 nouveaux).
- `GamePage` / `GameWaiting` partagés par les deux jeux ; `KidsZoneTab` sorti de `AnimIAApp`.
