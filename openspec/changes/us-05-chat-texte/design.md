## Contexte

Maquette « ChatBox » (`183:116`) : fond blanc ; bulle utilisateur verte à droite, heure dessous ;
bulle de l'interlocuteur gris très clair à gauche, avec avatar rond et nom au-dessus ; barre du bas
avec trombone à gauche, champ gris arrondi, appareil photo à droite. Les textes de la maquette sont
des textes d'exemple en anglais (« Jhon Abraham ») : on les remplace par la chenille et « AnimIA ».

## Décisions

1. **Heure** : `ChatMessage.sentAt: Long` (millisecondes), rempli par le ViewModel au moment de la
   création. Affichage `HH:mm` avec `DateTimeFormatter` (heure locale).
2. **Fil** : `ConversationContent` liste tous les messages ; la carte de l'animal reste en tête, les
   articles en fin de fil (US-11 les refera). Le bouton « Voir plus de détails » reste sous la
   dernière réponse. Défilement auto sur le dernier message (`animateScrollToItem`).
3. **Markdown léger** : fonction pure `lightMarkdown(String): AnnotatedString`, testée sur la JVM
   (`AnnotatedString` est du Kotlin pur). Gras d'abord, puis italique ; pas de Markdown complet
   (titres, listes) : les réponses sont courtes.
4. **Saisie** : le trombone de la maquette devient « + » (plus clair pour « autres façons »), avec
   le même menu que l'accueil (Galerie, Cri d'animal). Le micro et Envoyer partagent la place de
   droite, comme dans la plupart des messageries.

## Hors du ticket

- Réponse présentée par la mascotte avec « Une autre question ? » : US-09.
- Chargement et erreurs : US-10.
