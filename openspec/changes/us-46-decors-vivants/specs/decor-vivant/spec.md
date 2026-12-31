## ADDED Requirements

### Requirement: Photo de paysage par milieu
Le décor de chaque milieu SHALL afficher une photo de paysage embarquée dans l'appli, recadrée pour
remplir l'écran sans déformation, sans aucun appel réseau.

#### Scenario: Changement de jeu
- **WHEN** l'enfant passe du Quiz (forêt) au Memory (neige)
- **THEN** la photo de forêt laisse place à la photo de neige en fondu

#### Scenario: Mode avion
- **WHEN** le téléphone est hors ligne
- **THEN** la photo du décor s'affiche quand même

### Requirement: Décor animé
Le décor SHALL bouger en permanence de façon lente : zoom et glissement de la photo en boucle, halo de
lumière qui respire, et particules du milieu (feuilles, flocons, poussières dorées).

#### Scenario: Animation visible
- **WHEN** l'accueil Kids Zone est affiché pendant 10 secondes
- **THEN** le cadrage de la photo et la position des particules ont changé

#### Scenario: Animations supprimées
- **WHEN** le réglage Android « Supprimer les animations » est actif
- **THEN** la photo est affichée fixe, sans particules ni halo animé

### Requirement: Lisibilité préservée
Le voile de couleur du jeu SHALL garder le titre, la carte du jeu et la carte Fun Fact lisibles par-dessus
la photo, y compris avec le texte agrandi à 160 %.

#### Scenario: Titre sur la photo
- **WHEN** la photo de savane (ciel clair) est derrière le titre
- **THEN** le titre « Joue avec les animaux » reste lisible

### Requirement: Crédits des photos
Les auteurs et licences des photos du décor SHALL apparaître dans Réglages → Sources.

#### Scenario: Consultation des crédits
- **WHEN** l'utilisateur ouvre Réglages et lit les Sources
- **THEN** il voit les trois photos de décor avec leur auteur et leur licence
