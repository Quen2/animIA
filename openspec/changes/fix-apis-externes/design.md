## Context

Diagnostic du 2026-12-22 (émulateur + appels directs à l'API Groq avec la clé du projet) :
- `GET /models` répond 200 : la clé est valide. Les modèles texte disponibles sont `openai/gpt-oss-120b`,
  `openai/gpt-oss-20b`, `qwen/qwen3.8-27b`, `allam-2-7b`. Plus aucun Llama de chat.
- Test image : `qwen/qwen3.8-27b` décrit la photo envoyée ; `openai/gpt-oss-120b` répond 400
  (« content must be a string ») : il n'accepte pas d'image.
- Wikipédia : toutes les requêtes en 403. La politique de Wikimedia impose un `User-Agent` qui nomme
  l'app ; celui d'OkHttp par défaut est refusé.

## Goals / Non-Goals

**Goals :** que l'app réponde de nouveau, sans changer ses écrans ni son comportement attendu.

**Non-Goals :** message d'erreur clair quand un modèle disparaît (US-10) ; choix du modèle dans les
réglages.

## Decisions

### 1. `openai/gpt-oss-120b` pour le texte, `qwen/qwen3.8-27b` pour la photo
Le plus gros modèle texte disponible pour la qualité des réponses ; le seul modèle image disponible.
- *Alternative* : `qwen/qwen3.8-27b` pour tout (un seul modèle). Gardée en réserve : si
  gpt-oss donne de moins bonnes réponses en français à l'essai, on bascule, c'est une constante.
- `gpt-oss-120b` raisonne avant de répondre : vérifier que la limite de 800 jetons laisse assez de
  place à la réponse ; sinon la monter.

### 2. Modèles dans un objet `GroqModels`
`GroqModels.CHAT` et `GroqModels.VISION` dans `data/remote/groq/`, au lieu de constantes éparpillées
dans deux adaptateurs. Le prochain retrait de modèle = une ligne à changer.

### 3. `User-Agent` posé par un intercepteur sur le client Wikipédia
`AnimIA/<versionName> (Android student project)` (ASCII : un en-tête HTTP refuse les accents), construit depuis `BuildConfig.VERSION_NAME`. Pas
d'adresse e-mail : ce serait une donnée personnelle. `RetrofitFactory.create` prend un paramètre
optionnel `userAgent`.

### 3 bis. Même User-Agent pour les images
Les photos viennent de `upload.wikimedia.org`, qui refuse aussi les clients anonymes (403).
`AnimIAApplication` fournit à Coil un `ImageLoader` construit avec le client de `RetrofitFactory`.

### 4. Repli nom latin : exclure les deux premiers mots d'une question plus longue
Dans `FindQuestionSubjectUseCase`, une correspondance qui commence au tout début de la question
n'est gardée que si elle couvre toute la question. Règle simple et testable, qui laisse passer
« Vulpes vulpes » seul et « … le Vulpes vulpes ? ».

## Risks / Trade-offs

- [Groq retire encore des modèles] → Constantes regroupées ; US-10 affichera « service IA
  indisponible » au lieu de rien.
- [Un vrai nom latin en tête d'une phrase longue (« Vulpes vulpes vit où ? ») n'est plus reconnu
  par le repli] → Acceptable : le repli ne sert que quand l'IA est en panne, et l'IA extrait ce cas.
