- [x] 1.1 `mascot_book.xml` exporté de Figma.
- [x] 1.2 `AnswerCard` (illustration, bulle verte, heure, lien) et branchement dans le fil.
- [x] 1.3 `focusSignal` dans `ChatInputBar` relié au lien.
- [x] 1.4 Build + tests ; émulateur : réponse présentée par la mascotte, lien → clavier.

## Notes de réalisation (2026-12-28)
- Émulateur : « Parle-moi du renard roux » → réponse dans la bulle verte à côté de la chenille au
  livre, « Vulpes vulpes » en italique, puis « Voir plus de détails » et les 30 articles.
  « Une autre question ? » → focus dans le champ et clavier ouvert. 21 tests OK.
- Corrigé en testant : le focus seul n'ouvrait pas le clavier, on le demande explicitement
  (`LocalSoftwareKeyboardController.show()`).
- L'export SVG de Figma contenait des couleurs nommées (`white`) refusées par Android : converties
  en hexadécimal.
