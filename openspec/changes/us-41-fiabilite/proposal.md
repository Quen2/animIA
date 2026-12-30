# US-41 — Fiabilité (audit UX, points P1)

## Pourquoi
L'audit du 29/12 (`docs/AUDIT-UX.md`) a relevé cinq défauts qui bloquent ou trompent l'utilisateur :
dictée qui ne s'arrête jamais, tuile « Cri » proposée alors que la fonction est indisponible,
deux voix différentes dans la conversation, résumé d'article qui affiche un refus de l'IA,
photos d'animaux en collage.

## Ce qui change
- Dictée : délai de 8 s sans parole, message clair, texte entendu affiché.
- Cri : disponibilité testée au démarrage ; tuile grisée et message sans demande de micro si indisponible.
- Conversation : tous les messages de l'app viennent de la chenille, dans le même style.
- Article : un refus de l'IA n'est jamais affiché comme résumé.
- Photos : les mosaïques de races (« Exemple de races… ») sont écartées.

## Hors périmètre
Points P2 et P3 de l'audit (US-42, US-43).
