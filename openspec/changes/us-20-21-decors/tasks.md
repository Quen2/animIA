- [x] 1.1 `KidsScenes` (3 scènes, boucle, article) + tests.
- [x] 1.2 Port `Speaker` + `AndroidTextToSpeechSpeaker` ; conteneur.
- [x] 1.3 `DecorViewModel` (photos en mémoire, scène courante, animal touché) + tests.
- [x] 1.4 `DecorScene` (fond, médaillons, rebond, bulle, flèches, glissement) dans l'accueil Kids Zone.
- [x] 1.5 Build + tests ; émulateur : 3 décors, boucle, glissement, toucher → bulle, mode avion.

## Notes de réalisation (2026-12-29)
- Émulateur : forêt / neige / savane avec leurs 3 animaux ; flèches et glissement en boucle ;
  toucher → rebond + bulle (« Le renard roux », « L'autruche », « Le hérisson ») ; mode avion →
  initiales, toujours touchables. Voix non audible sur l'émulateur : à vérifier sur téléphone.
  54 tests OK (5 nouveaux).
- Bug trouvé par les tests : dans un `object`, les champs s'initialisent dans l'ordre d'écriture ;
  les constantes sont déclarées avant `ALL`.
- L'autruche avait une carte de répartition comme photo (fr.wikipedia) : la recherche d'image écarte
  désormais cartes et schémas (`looksLikePhoto`), ce qui sert aussi au quiz, au Memory et à la
  consultation.
- La bulle du nom est en haut de la scène (elle cachait l'animal du milieu).
- Fond provisoire en dégradés : à remplacer par les illustrations Figma dans `DecorBackground`.
