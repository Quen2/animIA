## Décisions

1. **Règle pure** : `SeekGame(animals, targets, round, tries, feedback)` — `tap(name)`, `isOver`.
   5 cibles distinctes parmi les 6 animaux du décor. Testé sur la JVM.
2. **Réutilisation** : `DecorBackground` (fond), `AnimalMedallion` (sorti de `DecorScene`, taille
   en paramètre, rebond ou tremblement), `KidsScenes.withArticle`, port `Speaker`.
3. **Places** : `KidsScenes.SEEK_SPOTS`, 6 positions qui ne se chevauchent pas (médaillons 72 dp).
4. **Photos** : `SeekViewModel` cherche les 6 photos en parallèle (`EncyclopediaRepository`), sans
   bloquer le jeu : initiale tant que la photo n'est pas là.
5. **Pas d'attente réseau** : contrairement au quiz, le jeu démarre tout de suite.
