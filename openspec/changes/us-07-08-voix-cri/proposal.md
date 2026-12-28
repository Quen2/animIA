## Why

La dictée envoie la question dès la fin de l'écoute, sans possibilité de corriger une erreur de
reconnaissance, et le texte en cours de dictée n'est jamais montré. Un refus de permission (micro,
appareil photo) ne déclenche aucun message : le bouton semble cassé. Pour les cris, l'échec donne un
message furtif, parfois technique (« yamnet.tflite absent de assets/ »). US-07 et US-08 du backlog.

## What Changes

- Dictée : le texte reconnu s'écrit en direct dans le champ, puis y reste ; l'utilisateur le corrige
  et l'envoie. Le bouton micro est vert pendant l'écoute.
- Permissions : si l'utilisateur accorde la permission, l'action demandée démarre aussitôt ; s'il
  refuse, un message explique pourquoi on en a besoin et qu'on peut l'autoriser dans les réglages.
- Cri : le résultat (ou l'échec) s'affiche dans le fil comme une réponse d'AnimIA ; plus de message
  technique.

## Capabilities

### New Capabilities
- `consultation-voix-cri`: dictée d'une question et reconnaissance d'un cri d'animal.

### Modified Capabilities
Aucune.

## Impact

`ChatViewModel.kt`, `ChatState.kt` (texte dicté), `ChatScreen.kt` (permissions),
`ChatInputBar.kt` (champ rempli par la dictée).
