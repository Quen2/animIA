- [x] 1.1 `ShortAnswer.clip` + tests (court inchangé, phrases entières, phrase unique coupée, sans ponctuation, Markdown conservé).
- [x] 1.2 `AskAssistantUseCase.answer` applique `clip` ; `answerInDetail` non ; consigne renforcée.
- [x] 1.3 Build + tests ; émulateur : « Parle-moi du renard roux » ≤ 45 mots, puis « Voir plus de détails » long.

## Notes de réalisation (2026-12-29)
- Mesure avant : « Parle-moi du renard roux » = 51 mots, centrée sur un article (SARS‑CoV‑2).
- Émulateur après : renard roux 40 mots, girafe 39 mots, présentation de l'animal d'abord ;
  « Voir plus de détails » = 331 mots, non raccourci. 93 tests OK (6 nouveaux).
