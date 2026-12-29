- [x] 1.1 Accueil : tuiles Photo / Cri, pilules Galerie / Voix, champ.
- [x] 1.2 Conversation : barre compacte [+] champ [micro].
- [x] 1.3 Boutons de réponse en FlowRow ; libellés sur une ligne.
- [x] 1.4 Clavier ouvert : chenille cachée, champ entier.
- [x] 1.5 Build, tests ; émulateur à 100 % et 130 % de texte.

## Notes de réalisation

- Vérifié dans l'émulateur à 100 % et à 160 % de texte avec affichage agrandi (densité 480) : accueil, saisie, réponse, détails, articles, réglages, tutoriel, Kids Zone, quiz.
- Réponse : la chenille passe au-dessus de la bulle, qui prend toute la largeur (avant : 3 ou 4 mots par ligne en texte agrandi).
- Touche Entrée : certains claviers envoient un saut de ligne au lieu de « Envoyer » ; le texte remontait hors du champ (capture « chien » coupé). Un saut de ligne envoie maintenant la question.
- Trouvé en testant : quota Groq de 100 requêtes par jour et par modèle. Quand le premier modèle est épuisé (429), le suivant prend le relais (`GroqModels.CHAT_CHAIN`) ; quand tout est épuisé, le message donne l'attente réelle (en-tête `retry-after`).
- Les erreurs de conversation restent dans le fil avec « Réessayer » (avant : bandeau qui disparaissait, l'utilisateur restait sans réponse).
- Photos Wikipédia : les collages (« Assemblage_chien.jpg ») sont écartés comme les cartes.
- Fun Fact : 3 lignes et « … » quand le texte est très agrandi.
