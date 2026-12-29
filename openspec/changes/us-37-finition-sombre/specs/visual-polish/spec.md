## ADDED Requirements

### Requirement: Tutoriel au style sombre
Le tutoriel SHALL utiliser le fond forêt assombri de l'accueil, des bulles sombres à texte clair
(contraste d'au moins 4,5:1) et un bouton pilule blanc à texte sombre. Chaque étape SHALL afficher un
grand titre blanc.

#### Scenario: Première étape
- **WHEN** l'appli est ouverte pour la première fois
- **THEN** le tutoriel montre un fond sombre, le titre de l'étape en blanc, la chenille, sa bulle
  sombre et le bouton blanc « Suivant ↗ »

#### Scenario: Dernière étape
- **WHEN** l'enfant arrive à la dernière étape
- **THEN** le bouton blanc indique « Débuter l'expérience ↗ » et ouvre l'accueil

### Requirement: Zones de toucher
Les boutons « Passer » et « Suivant » du tutoriel SHALL mesurer au moins 48 dp de haut.

#### Scenario: Mesure
- **WHEN** le test d'interface mesure les boutons
- **THEN** chacun fait au moins 48 dp de haut
