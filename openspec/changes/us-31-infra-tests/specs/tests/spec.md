## ADDED Requirements

### Requirement: Tests unitaires sans appareil
Le projet SHALL fournir des tests unitaires JVM, lancés par `./gradlew testDebugUnitTest` sans
téléphone ni émulateur, avec JUnit 4 et `kotlinx-coroutines-test` pour le code `suspend`.

#### Scenario: Lancer les tests
- **WHEN** un développeur lance `./gradlew testDebugUnitTest` sur une machine sans appareil Android
- **THEN** les tests du domaine s'exécutent et la commande échoue si l'un d'eux échoue

### Requirement: Domaine indépendant d'Android
Le package `domain` MUST NOT importer de classe `android.*`, pour que ses règles soient testables
sur la JVM.

#### Scenario: Vérifier les imports du domaine
- **WHEN** on cherche `import android` dans `app/src/main/kotlin/com/animia/mvp/domain/`
- **THEN** aucune ligne n'est trouvée

### Requirement: Identification d'un animal par photo
L'identification SHALL interroger d'abord la vision IA en ligne, puis le modèle local, selon ces
règles :
1. la réponse en ligne est gardée si sa confiance atteint le seuil (30 par défaut) ;
2. sinon, la réponse locale est gardée si elle existe ;
3. sinon, la réponse en ligne peu sûre est gardée si elle nomme un animal ;
4. sinon, le résultat est vide.
Une erreur d'un reconnaisseur MUST être traitée comme une absence de réponse, sans faire échouer
l'identification.

#### Scenario: IA en ligne sûre d'elle
- **WHEN** la vision en ligne répond « Renard roux » avec une confiance de 80
- **THEN** le résultat est « Renard roux » et le modèle local n'est pas interrogé

#### Scenario: IA en ligne peu sûre, modèle local disponible
- **WHEN** la vision en ligne répond avec une confiance de 10 et le modèle local répond « Loup gris »
- **THEN** le résultat est « Loup gris »

#### Scenario: Pas de réseau
- **WHEN** la vision en ligne lève une erreur et le modèle local répond « Loup gris »
- **THEN** le résultat est « Loup gris »

#### Scenario: Seule une réponse peu sûre existe
- **WHEN** la vision en ligne répond « Renard roux » avec une confiance de 10 et le modèle local ne
  reconnaît rien
- **THEN** le résultat est « Renard roux »

#### Scenario: Rien n'est reconnu
- **WHEN** la vision en ligne répond sans nom d'animal et le modèle local lève une erreur
- **THEN** le résultat est vide

#### Scenario: Pile au seuil
- **WHEN** la vision en ligne répond avec une confiance égale au seuil
- **THEN** sa réponse est gardée sans interroger le modèle local
