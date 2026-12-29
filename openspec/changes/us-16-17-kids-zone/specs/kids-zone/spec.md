## ADDED Requirements

### Requirement: Accueil Kids Zone
L'onglet Kids Zone SHALL afficher, sur fond prune (couleurs Kids) : le titre « KIDS ZONE », une
carte d'aperçu « Quiz des animaux » avec la chenille, un bouton « JOUER » (zone de toucher d'au
moins 48 dp) et une bulle « FUN FACT ». Le titre SHALL être lu comme un titre par TalkBack.

#### Scenario: Ouvrir la Kids Zone
- **WHEN** l'utilisateur touche le globe de la barre de navigation
- **THEN** l'écran affiche « KIDS ZONE », l'aperçu, « JOUER » et la bulle « FUN FACT »

#### Scenario: Jeux pas encore disponibles
- **WHEN** l'utilisateur touche « JOUER » avant que les jeux existent
- **THEN** la bulle affiche « Les jeux arrivent bientôt ! »

### Requirement: Barre d'état lisible
Dans la Kids Zone, les icônes de la barre d'état (heure, batterie) SHALL être claires ; dans les
autres onglets, foncées.

#### Scenario: Passer à la Kids Zone
- **WHEN** l'utilisateur passe de l'Accueil à la Kids Zone
- **THEN** les icônes de la barre d'état deviennent claires
