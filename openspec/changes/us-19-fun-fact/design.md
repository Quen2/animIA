## Décisions

1. **Règle testable** : `GetFunFactUseCase(assistant, bank, random)` choisit l'animal, appelle l'IA
   avec `AssistantPrompts.FUN_FACT`, puis filtre (`isSafeForKids`) ; tout échec → secours. Testé
   avec un faux `AssistantGateway`.
2. **Anecdotes de secours** (`FunFacts.FALLBACK`) : 6 faits vérifiés, écrits à la main (girafe,
   manchot empereur, hérisson, zèbre, ours polaire, hippopotame). Elles ne mentionnent que des
   animaux de la banque.
3. **Mots interdits** : liste courte (mort, mourir, tuer, sang, poison, venin, danger, peur,
   cadavre…), comparaison en minuscules et sans accents. Plus restrictive que nécessaire :
   l'anecdote de secours est toujours acceptable.
4. **Une phrase ou deux** : au-delà de 220 caractères → rejet (pas de coupure au milieu d'une
   phrase).
5. **Écran** : `KidsZoneViewModel` (une anecdote à la fois, `newFact()`), appelé à chaque entrée
   dans l'onglet (`LaunchedEffect`) et au toucher.
