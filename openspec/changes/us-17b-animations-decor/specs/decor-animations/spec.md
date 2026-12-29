## ADDED Requirements

### Requirement: Particules par décor
Chaque décor SHALL afficher une animation continue propre à son milieu : flocons qui tombent pour la
neige, feuilles qui tombent pour la forêt, nuages qui traversent le ciel pour la savane. Une
particule qui sort de la scène SHALL réapparaître de l'autre côté.

#### Scenario: Neige
- **WHEN** le décor « La neige » est affiché
- **THEN** des flocons tombent en continu sur toute la largeur de la scène

#### Scenario: Changement de décor
- **WHEN** l'enfant passe de la neige à la savane
- **THEN** les flocons disparaissent et les nuages apparaissent

### Requirement: Animaux vivants
Les animaux d'un décor SHALL monter et descendre doucement (amplitude de quelques dp, période de
2 à 3 secondes), avec un décalage entre eux. Le toucher et son rebond restent inchangés.

#### Scenario: Toucher pendant le mouvement
- **WHEN** l'enfant touche un animal en mouvement
- **THEN** le nom s'affiche comme avant

### Requirement: Respect de l'accessibilité
Quand le réglage Android « Supprimer les animations » est activé, les particules et la respiration
des animaux SHALL être désactivées. Les animations SHALL ne jamais capter les touchers.

#### Scenario: Animations supprimées
- **WHEN** l'échelle d'animation du système vaut 0
- **THEN** le décor est affiché sans particules et les animaux sont immobiles
