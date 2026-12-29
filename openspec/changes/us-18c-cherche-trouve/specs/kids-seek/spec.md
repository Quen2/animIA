## ADDED Requirements

### Requirement: Lancer le jeu
Le menu des jeux SHALL proposer « Cherche et trouve ». Le jeu affiche un décor tiré au hasard avec
les 6 animaux de son milieu et la consigne « Trouve <animal avec article> », aussi prononcée à voix
haute.

#### Scenario: Ouverture
- **WHEN** l'enfant touche « Cherche et trouve » dans le menu
- **THEN** un décor s'affiche avec 6 animaux et une consigne « Trouve … » (manche 1 sur 5)

### Requirement: Trouver l'animal
Toucher l'animal demandé SHALL afficher « Bravo ! », le faire rebondir et passer à la consigne
suivante. Toucher un autre animal SHALL afficher « Non, c'est <animal avec article>. Cherche
encore ! » et le faire trembler ; la consigne ne change pas. Chaque toucher compte un essai.

#### Scenario: Bon animal
- **WHEN** la consigne est « Trouve le zèbre » et l'enfant touche le zèbre
- **THEN** « Bravo ! » s'affiche et une nouvelle consigne apparaît

#### Scenario: Mauvais animal
- **WHEN** la consigne est « Trouve le zèbre » et l'enfant touche l'autruche
- **THEN** « Non, c'est l'autruche. Cherche encore ! » s'affiche et la consigne reste « Trouve le zèbre »

### Requirement: Fin de partie
Une partie SHALL compter 5 animaux différents à trouver. Ensuite, l'écran affiche « Tu as trouvé
les 5 animaux en <n> essais ! », « Rejouer » et « Retour ».

#### Scenario: Partie finie
- **WHEN** le 5ᵉ animal est trouvé
- **THEN** le message de fin avec le nombre d'essais s'affiche

### Requirement: Sans réseau
Sans photos, les médaillons SHALL afficher l'initiale de l'animal et le jeu SHALL rester jouable.

#### Scenario: Mode avion
- **WHEN** l'enfant lance le jeu en mode avion
- **THEN** les initiales s'affichent et toucher le bon animal donne « Bravo ! »
