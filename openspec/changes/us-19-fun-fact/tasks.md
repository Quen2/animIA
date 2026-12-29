- [x] 1.1 `AssistantPrompts.FUN_FACT`, `FunFacts.FALLBACK`.
- [x] 1.2 `GetFunFactUseCase` + tests (consigne, mot interdit, trop long, vide, erreur).
- [x] 1.3 `KidsZoneViewModel` ; bulle branchée (chargement, toucher, à chaque visite).
- [x] 1.4 Build + tests ; émulateur : anecdote à l'ouverture, toucher → nouvelle, mode avion → secours.

## Notes de réalisation (2026-12-28)
- Émulateur : anecdote dès l'ouverture ; chaque toucher de la bulle → autre animal (panda roux,
  grand-duc, écureuil roux…) ; nouvelle anecdote à chaque retour sur l'onglet ; mode avion →
  anecdote de secours (hérisson, hippopotame), sans message d'erreur. 42 tests OK (5 nouveaux).
- Espaces insécables dans les nombres des anecdotes de secours (« 7 000 » était coupé en fin de ligne).
- Le libellé « Nouvelle anecdote » est une action TalkBack, pas un texte affiché.
