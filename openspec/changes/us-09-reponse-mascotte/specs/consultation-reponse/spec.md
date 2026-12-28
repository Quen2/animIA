## ADDED Requirements

### Requirement: Réponse présentée par la mascotte
La dernière réponse de l'IA SHALL s'afficher à côté de la chenille au livre, dans une bulle verte
foncée (couleur primaire) au texte blanc, avec l'heure dessous, puis le bouton « Voir plus de
détails ». Les noms latins en `*italique*` restent en italique. TalkBack SHALL lire « Réponse
d'AnimIA » suivi du texte.

#### Scenario: Réponse sur le renard
- **WHEN** l'IA répond à « Parle-moi du renard roux »
- **THEN** la réponse apparaît dans la bulle verte à côté de la chenille au livre, puis les articles
  en dessous

#### Scenario: Deuxième question
- **WHEN** l'utilisateur pose une deuxième question et reçoit une réponse
- **THEN** seule la nouvelle réponse est présentée par la mascotte ; la précédente devient une bulle
  normale

### Requirement: Lien « Une autre question ? »
Sous la mascotte, « Une autre question ? » SHALL être un lien (zone de toucher d'au moins 48 dp) qui
met le curseur dans le champ de saisie et ouvre le clavier.

#### Scenario: Relancer
- **WHEN** l'utilisateur touche « Une autre question ? »
- **THEN** le champ « Écris ton message » prend le focus et le clavier s'ouvre
