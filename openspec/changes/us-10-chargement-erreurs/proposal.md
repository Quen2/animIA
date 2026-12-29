## Why

Quand quelque chose échoue, l'appli affiche le message technique brut de l'exception (« HTTP 401 »,
« Unable to resolve host… ») ou rien du tout, et il faut tout recommencer. Le backlog l'exige :
messages clairs, bouton « Réessayer », cas de la clé Groq morte (401) et cas « aucun article ».

## What Changes

- Traduire chaque erreur en message compréhensible : pas de réseau, service IA indisponible
  (401/403), trop de demandes (429), service en panne (5xx), autre.
- Bouton « Réessayer » dans le message d'erreur, qui relance la dernière action échouée (réponse de
  l'IA, photo, réponse détaillée, cri).
- Message neutre « Aucun article scientifique trouvé pour cet animal. » au lieu d'un vide.
- L'indicateur de chargement existant (identification, recherche d'articles, réflexion de l'IA)
  reste affiché pendant chaque étape.

## Capabilities

### New Capabilities
- `consultation-erreurs`: messages d'erreur, nouvel essai et états vides de la consultation.

### Modified Capabilities
Aucune.

## Impact

- Nouveau : `ui/consultation/ErrorMessages.kt` + test.
- `ChatState.kt` (`canRetry`), `ChatViewModel.kt` (dernière action, `retry()`), `ChatScreen.kt`
  (snackbar avec action), `ConversationContent.kt` (aucun article).
