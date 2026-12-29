## ADDED Requirements

### Requirement: Banque d'animaux
L'appli SHALL embarquer une banque d'au moins 15 animaux connus des enfants, chacun avec son nom
français, son nom latin et son milieu (forêt, neige ou savane), utilisée par les jeux.

#### Scenario: Banque complète
- **WHEN** un jeu demande les animaux
- **THEN** il reçoit au moins 15 animaux aux noms français tous différents

### Requirement: Lancer le quiz
Toucher « JOUER » dans la Kids Zone SHALL lancer le quiz « Reconnais l'animal ». Retour pendant la
partie SHALL ramener à l'accueil Kids Zone.

#### Scenario: Jouer
- **WHEN** l'enfant touche « JOUER »
- **THEN** l'écran du quiz s'ouvre sur la question 1 sur 5

### Requirement: Questions
Une partie SHALL compter 5 questions, chacune sur un animal différent : la photo de l'animal et 3
noms (la bonne réponse et 2 autres animaux de la banque), dans un ordre au hasard. Après un choix,
les boutons se bloquent ; la bonne réponse est marquée en vert ; le message est « Bravo ! » ou
« Raté, c'était : <nom> ». « Question suivante » passe à la suite.

#### Scenario: Bonne réponse
- **WHEN** l'enfant touche le bon nom
- **THEN** « Bravo ! » s'affiche et le score augmente de 1

#### Scenario: Mauvaise réponse
- **WHEN** l'enfant touche un autre nom
- **THEN** « Raté, c'était : <bon nom> » s'affiche et la bonne réponse est marquée en vert

### Requirement: Fin de partie
Après la 5ᵉ question, l'écran SHALL afficher « <n> bonnes réponses sur 5 », un encouragement
adapté au score, « Rejouer » (nouvelle partie, nouveaux animaux) et « Retour ».

#### Scenario: Rejouer
- **WHEN** l'enfant touche « Rejouer »
- **THEN** une nouvelle partie commence à la question 1 sur 5

### Requirement: Photos et réseau
Les photos viennent de Wikipédia. Pendant leur chargement, l'écran SHALL afficher la chenille et
« Je prépare les questions… ». Un animal sans photo SHALL être remplacé par un autre. Sans réseau,
l'écran SHALL afficher « Il faut internet pour voir les photos des animaux. » et « Réessayer ».

#### Scenario: Pas de réseau
- **WHEN** l'enfant touche « JOUER » en mode avion
- **THEN** le message « Il faut internet pour voir les photos des animaux. » et « Réessayer »
  s'affichent
