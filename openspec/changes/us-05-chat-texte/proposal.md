## Why

Le chat n'affiche que la dernière question et la dernière réponse : impossible de relire une
conversation. Les bulles n'ont ni heure ni auteur, et les réponses de l'IA montrent des astérisques
Markdown (`*Vulpes vulpes*`). La maquette « ChatBox » montre un vrai fil de discussion. US-05 est le
deuxième ticket de la piste A.

## What Changes

- Fil complet : toutes les questions et réponses, dans l'ordre, qui défile ; il descend
  automatiquement sur le dernier message.
- Bulles d'après « ChatBox » : utilisateur à droite (vert, texte blanc), IA à gauche (gris clair,
  texte foncé) avec l'avatar chenille et le nom « AnimIA » ; heure (HH:mm) sous chaque bulle.
- Mise en forme légère des réponses : `*texte*` et `**texte**` deviennent de l'italique / du gras,
  sans astérisques visibles.
- Fond du chat blanc, comme la maquette.
- Barre de saisie d'après « ChatBox » : bouton « + » à gauche (Galerie, Cri d'animal), champ gris
  arrondi « Écris ton message », appareil photo à droite ; micro quand le champ est vide, bouton
  envoyer dès qu'il y a du texte.

## Capabilities

### New Capabilities
- `consultation-chat`: fil de discussion de la consultation (messages, heure, saisie).

### Modified Capabilities
Aucune.

## Impact

- `ui/consultation/ChatState.kt` (heure du message), `ChatViewModel.kt` (horodatage).
- `ui/consultation/components/MessageBubble.kt`, `ConversationContent.kt`, `ChatInputBar.kt`.
- Nouveau : `ui/consultation/components/LightMarkdown.kt` + son test unitaire.
