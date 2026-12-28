## 1. Infrastructure
- [ ] 1.1 Ajouter `junit` 4.13.2 et `kotlinx-coroutines-test` au catalogue et à `app/build.gradle.kts`
      (lignes identiques aux PR #2 et #3).

## 2. Domaine sans Android
- [ ] 2.1 Rendre `AnimalImageRecognizer` générique `<in P>` et retirer `import android.graphics.Bitmap`
      de `Ports.kt` (mettre à jour le commentaire du compromis).
- [ ] 2.2 Rendre `IdentifyAnimalFromPhotoUseCase` générique `<P>`.
- [ ] 2.3 Préciser `Bitmap` dans `GroqVisionRecognizer`, `TfliteImageRecognizer`, `AppContainer`,
      `ChatViewModel`.
- [ ] 2.4 Vérifier : `grep -rn "import android" domain/` ne renvoie rien.

## 3. Tests
- [ ] 3.1 `IdentifyAnimalFromPhotoUseCaseTest` : un test par scénario de la spec (6), avec un faux
      reconnaisseur écrit à la main.
- [ ] 3.2 `testDebugUnitTest` passe.

## 4. Documentation et vérification
- [ ] 4.1 `docs/ARCHITECTURE.md` : section « Tests » (commande, emplacement, faux plutôt que mocks).
- [ ] 4.2 `assembleDebug` passe ; photo de renard depuis la galerie toujours reconnue dans l'appli
      (test dans le navigateur).
