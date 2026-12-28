## Why

Le projet n'a aucun test automatique sur `develop` : on ne peut pas vérifier qu'une US ne casse pas
le travail du binôme, sinon en relançant l'appli à la main. Le plan prévoit une infrastructure de
test dès la semaine 1 (US-31), pour que chaque piste écrive ses tests au fil de l'eau (US-25 à US-30).

Premier cas visé : l'identification par photo, qui combine la vision IA en ligne et le modèle local
hors ligne. C'est la règle métier la plus fragile (seuil de confiance, replis), et aujourd'hui elle
n'est testable qu'avec un téléphone, parce que le domaine dépend du type Android `Bitmap`.

## What Changes

- Ajouter JUnit 4 et `kotlinx-coroutines-test` aux dépendances de test (mêmes lignes que dans les
  PR #2 et #3, pour que les fusions ne se gênent pas).
- Rendre le domaine indépendant d'Android pour la photo : le port `AnimalImageRecognizer` et
  `IdentifyAnimalFromPhotoUseCase` deviennent génériques sur le type de la photo. Les adaptateurs
  Groq et TFLite restent sur `Bitmap` ; le domaine n'importe plus rien d'Android.
- Tester `IdentifyAnimalFromPhotoUseCase` sans téléphone, avec de faux reconnaisseurs.
- Documenter comment lancer les tests et où les ranger (`docs/ARCHITECTURE.md`).

## Capabilities

### New Capabilities
- `tests`: tests unitaires du domaine, lancés sans appareil, et règle d'identification par photo
  qu'ils vérifient.

### Modified Capabilities
Aucune.

## Impact

- `gradle/libs.versions.toml`, `app/build.gradle.kts` : dépendances de test.
- `domain/port/Ports.kt`, `domain/usecase/IdentifyAnimalFromPhotoUseCase.kt` : générique `<P>`.
- `data/remote/groq/GroqVisionRecognizer.kt`, `data/ml/TfliteImageRecognizer.kt`,
  `di/AppContainer.kt`, `ui/consultation/ChatViewModel.kt` : précisent `Bitmap`.
- Nouveau : `app/src/test/kotlin/com/animia/mvp/domain/usecase/IdentifyAnimalFromPhotoUseCaseTest.kt`.
- Aucun changement visible dans l'appli.
