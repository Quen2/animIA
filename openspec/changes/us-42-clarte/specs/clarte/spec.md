## ADDED Requirements

### Requirement: Démarrage sans flash blanc
L'écran de démarrage SHALL utiliser le fond sombre de l'app (`#141611`).

#### Scenario: Premier lancement
- **WHEN** l'app démarre
- **THEN** le fond du démarrage est sombre et enchaîne sans rupture sur le tutoriel

### Requirement: Tutoriel lisible
Le tutoriel SHALL afficher une seule bulle, celle de l'étape en cours, juste sous le titre.

#### Scenario: Étape 3
- **WHEN** l'utilisateur arrive à l'étape 3
- **THEN** seule la bulle de l'étape 3 est affichée, sans les bulles des étapes 1 et 2

### Requirement: Nouvelle question explicite
Le bouton qui vide la conversation SHALL porter le texte « Nouvelle question ».

#### Scenario: Conversation en cours
- **WHEN** une conversation est affichée
- **THEN** une pilule « Nouvelle question » est visible en haut à droite

### Requirement: Résultat d'identification affiché comme tel
Après une photo ou un cri reconnu, l'app SHALL afficher une étiquette « Identifié : nom · nom latin » sous la photo, sans écrire de phrase à la place de l'utilisateur.

#### Scenario: Photo de renard
- **WHEN** la photo est reconnue comme « Renard roux, Vulpes vulpes »
- **THEN** sous la photo s'affiche « Identifié : Renard roux · Vulpes vulpes »
- **AND** la phrase envoyée à l'IA n'apparaît pas dans le fil

### Requirement: Chargement au style de la chenille
Pendant l'identification, la recherche ou la réponse, l'indicateur SHALL utiliser les couleurs de l'app, et l'avatar de l'animal SHALL montrer la chenille tant que la photo charge.

#### Scenario: Réponse en cours
- **WHEN** l'IA prépare sa réponse
- **THEN** l'indicateur « La chenille réfléchit… » s'affiche sur fond sombre, pas sur une pilule blanche

### Requirement: Kids Zone reconnaissable
L'onglet Kids Zone SHALL utiliser une icône de jouet.

#### Scenario: Barre du bas
- **WHEN** la barre du bas est affichée
- **THEN** l'onglet Kids Zone montre une icône de jouet, pas un globe

### Requirement: Suppression annulable
Après la suppression d'une consultation, l'historique SHALL proposer « Annuler » pendant quelques secondes.

#### Scenario: Suppression par erreur
- **WHEN** l'utilisateur supprime une consultation puis touche « Annuler »
- **THEN** la consultation réapparaît
