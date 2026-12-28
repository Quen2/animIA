## 1. Infrastructure
- [x] 1.1 Ajouter `junit` 4.13.2 et `kotlinx-coroutines-test` au catalogue et à `app/build.gradle.kts`
      (lignes identiques aux PR #2 et #3).

## 2. Domaine sans Android
- [x] 2.1 Rendre `AnimalImageRecognizer` générique `<in P>` et retirer `import android.graphics.Bitmap`
      de `Ports.kt` (mettre à jour le commentaire du compromis).
- [x] 2.2 Rendre `IdentifyAnimalFromPhotoUseCase` générique `<P>`.
- [x] 2.3 Préciser `Bitmap` dans `GroqVisionRecognizer`, `TfliteImageRecognizer`, `AppContainer`,
      `ChatViewModel`.
- [x] 2.4 Vérifier : `grep -rn "import android" domain/` ne renvoie rien.

## 3. Tests
- [x] 3.1 `IdentifyAnimalFromPhotoUseCaseTest` : un test par scénario de la spec (6), avec un faux
      reconnaisseur écrit à la main.
- [x] 3.2 `testDebugUnitTest` passe.

## 4. Documentation et vérification
- [x] 4.1 `docs/ARCHITECTURE.md` : section « Tests » (commande, emplacement, faux plutôt que mocks).
- [x] 4.2 `assembleDebug` passe ; photo de renard depuis la galerie toujours reconnue dans l'appli
      (test dans le navigateur).

## Notes de réalisation (2026-12-28)
- Le test « rien n'est reconnu » a échoué au premier lancement : une réponse en ligne sans nom
  d'animal mais très confiante était renvoyée telle quelle. L'adaptateur Groq filtre déjà ce cas,
  donc l'appli n'était pas touchée, mais le cas d'usage ne le garantissait pas. Corrigé : une erreur
  ou une réponse sans nom d'animal comptent comme « rien reconnu », quel que soit l'adaptateur.
- 4.2 vérifié dans le navigateur avec le correctif des API (PR #3) appliqué dans la copie de test :
  sans lui, Groq répond 404 sur `develop`. Photo de la galerie → « Renard roux / Vulpes vulpes »,
  réponse, 30 articles.
- Limite constatée, hors ticket : MediaPipe 0.10.20 n'embarque pas de version x86_64, donc le repli
  hors ligne (TFLite) et la reconnaissance des cris ne marchent pas sur l'émulateur 64 bits. Sur un
  vrai téléphone (arm64), ils sont présents. À tester sur téléphone.
