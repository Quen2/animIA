## 1. Modèle
- [x] 1.1 `ChatMessage.sentAt`, rempli dans `ChatViewModel`.

## 2. Affichage
- [x] 2.1 `lightMarkdown` + tests (gras, italique, astérisque isolé, texte sans Markdown).
- [x] 2.2 `MessageBubble` : couleurs, avatar + nom pour l'IA, heure.
- [x] 2.3 `ConversationContent` : fil complet, fond blanc, défilement auto.
- [x] 2.4 `ChatInputBar` : « + » avec menu, champ gris, appareil photo, micro / Envoyer.

## 3. Vérification
- [x] 3.1 Build + tests.
- [x] 3.2 Émulateur : deux questions de suite, heure, italique, micro → Envoyer.

## Notes de réalisation (2026-12-28)
- Vérifié dans l'émulateur : « Parle-moi du renard roux » puis « Que mange-t-il ? » → les deux
  échanges dans le fil, heures 11:32 / 11:33, avatar chenille + « AnimIA », « Vulpes vulpes » sans
  astérisques. 4 tests `LightMarkdownTest` ; 16 tests au total.
- Défilement auto : avec le clavier ouvert, la liste peut s'arrêter un peu sous le début de la
  dernière réponse (la place se réduit pendant le défilement). À reprendre dans US-32 si gênant.
