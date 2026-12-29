## ADDED Requirements

### Requirement: Pages glissables
L'appli SHALL présenter trois pages dans cet ordre : Historique, Accueil, Kids Zone. L'Accueil SHALL
être la page de départ et l'onglet du milieu de la barre de navigation. Glisser le doigt
horizontalement SHALL passer à la page voisine, et la barre SHALL suivre.

#### Scenario: Glisser vers la Kids Zone
- **WHEN** l'utilisateur glisse de droite à gauche sur l'Accueil
- **THEN** la Kids Zone s'affiche et son onglet devient actif

#### Scenario: Toucher un onglet
- **WHEN** l'utilisateur touche « Historique » dans la barre
- **THEN** la page Historique s'affiche en glissant

#### Scenario: Retour
- **WHEN** l'utilisateur appuie sur Retour depuis l'Historique ou la Kids Zone
- **THEN** l'Accueil s'affiche ; un nouveau Retour quitte l'appli

### Requirement: Réglages en haut à gauche
L'Accueil SHALL afficher une roue dentée en haut à gauche qui ouvre les Réglages par-dessus la page ;
Retour SHALL les fermer.

#### Scenario: Ouvrir les réglages
- **WHEN** l'utilisateur touche la roue dentée
- **THEN** l'écran Réglages s'affiche ; Retour ramène à l'Accueil

### Requirement: Saisie sur l'accueil
L'Accueil SHALL afficher la mascotte puis, juste dessous, un champ de question éditable sur place,
sans titre « AnimIA ». Sous le champ, quatre boutons nommés SHALL être visibles : Photo, Galerie,
Voix, Cri. Toucher le champ SHALL ouvrir le clavier sans changer d'écran.

#### Scenario: Écrire une question
- **WHEN** l'utilisateur touche le champ et tape sa question
- **THEN** le clavier s'ouvre, la mascotte et le champ restent visibles, et le texte s'affiche dans le champ

#### Scenario: Envoyer
- **WHEN** l'utilisateur envoie sa question
- **THEN** la conversation s'affiche sur la même page, sur le même fond, avec le champ en bas

#### Scenario: Boutons visibles
- **WHEN** l'Accueil est affiché
- **THEN** les boutons Photo, Galerie, Voix et Cri sont visibles avec leur nom, sans menu à ouvrir

### Requirement: Style sombre de la consultation
Les pages de consultation SHALL utiliser un fond vert très sombre avec la photo de forêt assombrie,
du texte blanc ou gris clair, des boutons pilule blancs, et une barre de navigation en pilule sombre
translucide dont l'onglet actif est une pilule blanche. Les contrastes SHALL respecter 4,5:1 pour le
texte normal.

#### Scenario: Barre de navigation
- **WHEN** l'Accueil est affiché
- **THEN** la barre du bas est une pilule sombre translucide et l'onglet « Accueil » est une pilule blanche au milieu
