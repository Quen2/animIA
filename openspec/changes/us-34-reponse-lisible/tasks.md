- [x] 1.1 Consignes : détails 80–110 mots, résumé ≤ 60 mots, titres ; garde-fou `ShortAnswer.clip`.
- [x] 1.2 `TranslateTitlesUseCase` + tests (lecture numérotée, lignes manquantes, échec).
- [x] 1.3 État + ViewModel : titres traduits chargés après les articles.
- [x] 1.4 Écran : en-tête compact, bulle, boutons « Plus de détails » / « Articles (N) », page des articles, titres traduits.
- [x] 1.5 Build + tests ; émulateur : réponse sans défiler, détails, articles, titre traduit, captures.

## Notes de réalisation (2026-12-29)
- Émulateur : « Parle-moi du renard roux » → en-tête, réponse et boutons visibles sans défiler ;
  « Plus de détails » → ~95 mots, tient sur l'écran ; « Articles (30) » → page des articles aux titres
  traduits (« Les canidés sauvages peuvent contracter le Covid-19 ») ; détail → titre français +
  titre original + résumé court. 101 tests OK (5 nouveaux).
