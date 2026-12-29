## ADDED Requirements

### Requirement: Autorisations
L'écran « Réglages » SHALL montrer, pour l'appareil photo et le micro, l'état de la permission
(« Autorisé » ou « Non autorisé ») et un bouton « Gérer » (zone de toucher d'au moins 48 dp) qui
ouvre la page de l'appli dans les réglages du téléphone. L'état SHALL être relu quand l'utilisateur
revient dans l'appli.

#### Scenario: Micro refusé puis autorisé
- **WHEN** le micro n'est pas autorisé, l'utilisateur touche « Gérer », l'autorise dans les réglages
  du téléphone puis revient
- **THEN** la ligne « Micro » affiche « Autorisé »

### Requirement: À propos
L'écran SHALL afficher la version de l'appli et d'où viennent les informations : articles PubMed,
fiches et photos Wikipédia (licence CC BY-SA), réponses générées par une IA (Groq) qui peut se
tromper, reconnaissance hors ligne avec des modèles Google (MediaPipe, YAMNet), polices Rubik et
Josefin Sans (licence SIL OFL), et la mention « Projet étudiant ».

#### Scenario: Lire les sources
- **WHEN** l'utilisateur ouvre l'onglet « Réglages »
- **THEN** la carte « À propos » affiche « Version 0.1.0 » et les sources ci-dessus
