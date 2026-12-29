## Décisions

1. **URL dans le modèle** : `KidsAnimal.photoUrl` contient l'URL Commons (miniature 960 px, vérifiée
   en HTTP 200 le 2026-12-29). Pas de photo embarquée dans l'APK : il pèse déjà 120 Mo.
2. **Secours** : `KidsPhotos.find(animal)` renvoie la photo choisie, sinon `findImage` Wikipédia.
   Les trois écrans Kids (décor, jeux, Cherche et trouve) passent par là.
3. **Memory** : `MemoryCard(animalName, imageUrl)` ; `start` crée deux cartes identiques par animal.
   La règle de paire (même animal) ne change pas.
