## Why

La dernière réponse de l'IA s'affiche comme n'importe quel message, alors que la maquette (écran
« Articles ») la fait présenter par la chenille qui tient un livre, dans une grande bulle verte, avec
« Une autre question ? » sous la mascotte. Le texte « Une autre question ? » actuel n'est qu'une
étiquette qu'on ne peut pas toucher. US-09 du backlog.

## What Changes

- La dernière réponse de l'IA est présentée par la chenille au livre (illustration vectorielle
  exportée de Figma) dans une bulle verte foncée au texte blanc, pointe vers la mascotte.
- « Une autre question ? », sous la mascotte, devient un lien : il place le curseur dans le champ et
  ouvre le clavier.
- Les réponses précédentes restent des bulles de discussion normales ; les articles restent dessous.

## Capabilities

### New Capabilities
- `consultation-reponse`: présentation de la réponse de l'IA.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `res/drawable/mascot_book.xml`, `ui/consultation/components/AnswerCard.kt`.
Modifiés : `ConversationContent.kt`, `ChatInputBar.kt` (signal de focus), `ChatScreen.kt`.
