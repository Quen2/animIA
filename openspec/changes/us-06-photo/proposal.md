## Why

Après une photo, le fil n'affiche qu'un texte (« J'ai pris en photo : … ») : on ne voit pas la photo
envoyée, et pendant l'identification rien n'apparaît dans le fil. Quand aucun animal n'est reconnu,
un message furtif disparaît et la photo est perdue. US-06 demande l'aperçu dans le fil et un message
clair.

## What Changes

- La photo (appareil ou galerie) apparaît tout de suite dans le fil, dans une bulle utilisateur,
  avec l'indicateur « Identification en cours… » dessous.
- Une fois l'animal reconnu, la légende de la bulle devient « J'ai pris en photo : Renard roux
  (Vulpes vulpes). Peux-tu m'en parler ? » et la consultation continue comme avant.
- Aucun animal reconnu : AnimIA répond dans le fil « Je ne reconnais pas d'animal sur cette
  photo… » avec un conseil, au lieu d'un message qui disparaît.

## Capabilities

### New Capabilities
- `consultation-photo`: envoi d'une photo dans la consultation.

### Modified Capabilities
Aucune.

## Impact

`ChatState.kt` (`imageUri`), `ChatViewModel.kt` (flux photo), `MessageBubble.kt` (image).
