## Contexte

`IdentifyAnimalFromPhotoUseCase` reçoit une `android.graphics.Bitmap`. Dans un test JVM, `Bitmap`
vient d'un android.jar factice : on ne peut pas en créer une (`Bitmap.createBitmap` lève
« Stub! », ou renvoie null avec `isReturnDefaultValues`). `Ports.kt` documente ce compromis
(« sans gain réel pour ce projet ») ; le gain apparaît maintenant : tester la règle sans appareil.

## Décisions

### 1. Port et cas d'usage génériques sur le type de photo
```kotlin
interface AnimalImageRecognizer<in P> { suspend fun recognize(photo: P): RecognizedAnimal? }
class IdentifyAnimalFromPhotoUseCase<P>(primary: AnimalImageRecognizer<P>, fallback: AnimalImageRecognizer<P>, …)
```
Les adaptateurs implémentent `AnimalImageRecognizer<Bitmap>` ; l'appli manipule
`IdentifyAnimalFromPhotoUseCase<Bitmap>`. Les tests utilisent `String` comme fausse photo.
C'est l'inversion des dépendances (D de SOLID) : le domaine définit le contrat, Android reste dans
`data`.

Alternatives écartées :
- **Robolectric** : simule Android dans les tests, mais lent (plusieurs secondes par classe) et
  lourd pour une règle qui n'a rien d'Android.
- **Mockito pour créer une fausse `Bitmap`** : une dépendance de plus juste pour contourner le type,
  et le domaine resterait lié à Android.
- **Type image maison (`Photo(bytes)`)** : obligerait à convertir l'image dans chaque adaptateur,
  sans bénéfice ici.

### 2. Faux reconnaisseurs écrits à la main
Une petite classe `FakeRecognizer(result, error)` qui compte ses appels suffit : pas de
bibliothèque de mock. Elle sert à vérifier que le modèle local n'est pas appelé quand l'IA en ligne
est sûre d'elle.

### 3. Dépendances alignées sur les PR #2 et #3
Mêmes lignes, au même endroit, que dans ces deux branches : Git fusionne des ajouts identiques sans
conflit, quel que soit l'ordre de fusion.

## Risques

- **Conflit avec US-22 ou d'autres branches** sur `ChatViewModel` : le changement s'y limite au type
  du paramètre (`IdentifyAnimalFromPhotoUseCase<Bitmap>`). Faible.
