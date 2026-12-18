# Architecture d'AnimIA

## Le choix : hexagonale légère + MVVM

Le cours dit : *« pour un MVP, monolithe ou CRUD ; pour une logique métier riche, hexagonale »*.
AnimIA est entre les deux. L'app reste **un seul module** (pas de microservices), mais elle parle à
**cinq technologies externes** (Groq chat, Groq vision, PubMed, Wikipédia, modèles TFLite/YAMNet) et
contient de vraies règles (repli hors ligne, cascade de recherche, fiche Wikipédia quand PubMed est
vide). On isole donc ces règles du reste avec des **ports et adaptateurs**, sans multiplier les
modules Gradle.

Côté écran, Android impose déjà **MVVM** : `Screen` (vue Compose) → `ViewModel` (état) → cas d'usage.

```
        ui (Compose + ViewModel)
                 │ appelle
                 ▼
        domain/usecase  ──utilise──►  domain/port (interfaces)
                                             ▲
                                             │ implémentent
                                  data (adaptateurs Groq, PubMed, Wikipédia, TFLite…)

        di/AppContainer : seul endroit qui relie un port à son adaptateur
```

**Règle de dépendance** : `domain` n'importe jamais `data` ni `ui`. `ui` n'importe jamais `data`
(sauf `PhotoLoader` et `SpeechRecognizerHelper`, liés au matériel Android). Si on a besoin d'un
service externe dans un cas d'usage, on crée un **port** dans `domain/port`, puis son adaptateur
dans `data`.

Compromis assumé : le port photo reçoit un `android.graphics.Bitmap`. Créer un type image maison
ajouterait une conversion sans rien apporter ici.

## Où mettre quoi

| Je veux…                                   | Je crée / modifie                                                   |
|--------------------------------------------|---------------------------------------------------------------------|
| un nouvel écran                            | `ui/<fonctionnalité>/XxxScreen.kt` + `XxxViewModel.kt` + `components/` |
| une nouvelle règle métier                  | `domain/usecase/XxxUseCase.kt` (une classe = une action)           |
| appeler une nouvelle API / une base locale | un port dans `domain/port`, un adaptateur dans `data/…`            |
| un composant réutilisé par deux écrans     | `ui/components/`                                                    |
| une couleur, une police, une forme         | `ui/theme/`                                                         |
| brancher le tout                           | `di/AppContainer.kt` + la `Factory` du ViewModel                    |

## Ce que la refacto a changé (et pourquoi)

| Avant                                                     | Après                                                                                 | Principe du cours |
|-----------------------------------------------------------|---------------------------------------------------------------------------------------|-------------------|
| `ChatViewModel` de 433 lignes : photo, son, PubMed, Wikipédia, prompts, état | ViewModel qui orchestre seulement + 4 cas d'usage                       | **S**RP |
| `ChatScreen` de 491 lignes                                | 1 écran + 4 composants (`ConsultationTopBar`, `ConsultationHome`, `ConversationContent`, `ChatInputBar`) + `AnimIABottomBar` | SRP |
| `AnimIARepository` fourre-tout (Groq + PubMed + prompts)  | `GroqAssistantGateway`, `GroqVisionRecognizer`, `LlmAnimalNameExtractor`, `PubMedArticleRepository`, `AssistantPrompts` | SRP, ISP |
| ViewModel qui crée lui-même `AnimIARepository()`, `GroqClient`, `WikipediaClient` | ViewModel qui reçoit ses cas d'usage par le constructeur ; cas d'usage qui reçoivent des interfaces | **D**IP |
| 3 objets `XxxClient` avec chacun leur OkHttp/Retrofit     | `RetrofitFactory` unique                                                              | DRY, Factory |
| Repli vision → TFLite codé en dur dans le ViewModel       | `IdentifyAnimalFromPhotoUseCase(primary, fallback)` : deux reconnaisseurs interchangeables | **O**CP, Strategy |
| `PubMedArticle` utilisé partout, même pour Wikipédia      | modèle du domaine `ScientificArticle` ; `EncyclopediaEntry.toArticle()` convertit une fiche | Adapter |
| Parsing « COMMON: … » copié deux fois                     | `LabeledAnswer`                                                                       | DRY |

Le comportement de l'app ne change pas : mêmes appels, mêmes replis, mêmes messages.

## Design patterns utilisés

| Pattern  | Où                                                                                   | Pourquoi ici |
|----------|--------------------------------------------------------------------------------------|--------------|
| Adapter  | tout `data/` (`GroqAssistantGateway`, `PubMedArticleRepository`, `TfliteImageRecognizer`…) ; `EncyclopediaEntry.toArticle()` | brancher des API tierces sur les interfaces du domaine |
| Strategy | `AnimalImageRecognizer` : vision Groq **ou** TFLite, choisis dans `IdentifyAnimalFromPhotoUseCase` | changer d'algorithme de reconnaissance sans toucher au cas d'usage |
| Factory  | `RetrofitFactory`, `ChatViewModel.Factory`                                           | centraliser la création d'objets configurés |
| Singleton| `AppContainer` (une instance, portée par `AnimIAApplication`)                        | partager les clients HTTP et les modèles chargés. Pas d'`object` global : le conteneur reste remplaçable en test |
| Observer | `StateFlow<ChatUiState>` observé par Compose (`collectAsState`)                      | l'écran se met à jour seul quand l'état change |

Pas de Decorator pour l'instant : aucun besoin réel. Candidat plus tard : un `ArticleRepository`
avec cache (`CachedArticleRepository` qui enveloppe `PubMedArticleRepository`).

## POO dans le code

- **Encapsulation** : `_state` privé, seul `state` en lecture est exposé ; les adaptateurs cachent leurs URL, modèles et clés.
- **Abstraction** : le ViewModel appelle `identifyAnimalFromPhoto(photo)` sans savoir qu'il y a Groq et TFLite derrière.
- **Polymorphisme** : `GroqVisionRecognizer` et `TfliteImageRecognizer` répondent tous deux à `recognize(photo)`.
- **Composition plutôt qu'héritage** : les cas d'usage *ont* des ports, rien n'hérite de rien (hors classes Android imposées).

## Tester

Les cas d'usage ne dépendent que d'interfaces : on les teste avec de faux adaptateurs écrits à la
main, sans réseau. Exemple : un faux `AnimalImageRecognizer` qui renvoie un animal à 10 % de
confiance permet de vérifier que `IdentifyAnimalFromPhotoUseCase` passe bien au repli local.
