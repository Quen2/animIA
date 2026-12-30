## ADDED Requirements

### Requirement: Verre dépoli sur les panneaux
Les panneaux posés sur une photo SHALL flouter ce qui est derrière eux, avec une teinte de la couleur du
thème et un filet lumineux, côté consultation comme côté Kids Zone.

#### Scenario: Carte sur la photo
- **WHEN** une carte (réponse de la chenille, article, historique, carte du jeu) est affichée sur la photo de fond
- **THEN** la partie de la photo derrière la carte apparaît floutée et teintée, et le texte de la carte reste lisible

#### Scenario: Barre de navigation
- **WHEN** l'utilisateur fait défiler une page derrière la barre de navigation
- **THEN** le contenu qui passe derrière la barre apparaît flouté

#### Scenario: Ancien Android
- **WHEN** l'appli tourne sur Android 11 ou moins
- **THEN** les panneaux gardent une teinte couvrante sans flou, et le texte reste lisible

### Requirement: Décor pendant les jeux
Le décor animé du milieu du jeu SHALL rester en fond pendant les parties de Quiz, Memory et Cherche et trouve.

#### Scenario: Partie de Memory
- **WHEN** l'enfant lance le Memory
- **THEN** la photo animée de la neige reste en fond derrière la grille de cartes

#### Scenario: Retour à l'accueil Kids Zone
- **WHEN** l'enfant revient au menu des jeux
- **THEN** le même décor reste affiché sans clignotement
