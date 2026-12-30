## ADDED Requirements

### Requirement: Fun Fact fiable et lisible
L'anecdote SHALL s'afficher en 17 sp au moins et la consigne de l'IA SHALL interdire les cris, onomatopées et comportements inventés.

#### Scenario: Nouvelle anecdote
- **WHEN** l'enfant touche la bulle Fun Fact
- **THEN** l'anecdote s'affiche en texte d'au moins 17 sp
- **AND** la consigne envoyée à l'IA interdit d'inventer un cri ou un comportement

### Requirement: Consigne du Memory
L'écran du Memory SHALL afficher une consigne au-dessus de la grille.

#### Scenario: Début de partie
- **WHEN** une partie de Memory commence
- **THEN** la phrase « Retourne deux cartes pour trouver les paires d'animaux. » est affichée

### Requirement: Articles lisibles
Le sous-titre de la liste d'articles SHALL utiliser une couleur de texte contrastée et chaque article SHALL afficher l'année avant la revue.

#### Scenario: Liste d'articles
- **WHEN** la liste d'articles s'ouvre
- **THEN** chaque ligne indique « 2022 · Animal genetics » plutôt que « Animal genetics · 2022 »

### Requirement: À propos court
La section « À propos » SHALL tenir en trois lignes, avec les sources et licences dans un bloc repliable.

#### Scenario: Réglages
- **WHEN** l'utilisateur ouvre les Réglages
- **THEN** « À propos » montre la version, l'avertissement sur l'IA et « Sources et licences » à déplier

### Requirement: Icône de l'app
L'icône de l'app SHALL représenter la chenille sur le fond sombre de l'app.

#### Scenario: Écran d'accueil du téléphone
- **WHEN** l'app est installée
- **THEN** son icône montre la chenille, pas une silhouette générique

### Requirement: Heure discrète
Dans la conversation, l'heure d'un message SHALL n'apparaître que si elle diffère de celle du message précédent.

#### Scenario: Deux messages dans la même minute
- **WHEN** deux messages de l'utilisateur sont envoyés à 16:33
- **THEN** l'heure 16:33 n'est affichée qu'une fois
