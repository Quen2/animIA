## ADDED Requirements

### Requirement: Trois destinations principales
L'app SHALL proposer trois destinations atteignables depuis la barre du bas : Accueil
(consultation), Kids Zone et Réglages. L'Accueil SHALL être la destination de départ.

#### Scenario: Ouverture de l'app
- **WHEN** l'utilisateur ouvre l'app
- **THEN** l'écran de consultation s'affiche et l'entrée Accueil est active dans la barre

#### Scenario: Aller dans la Kids Zone
- **WHEN** l'utilisateur touche le globe de la barre
- **THEN** l'écran Kids Zone s'affiche et le globe devient l'entrée active

#### Scenario: Aller dans les réglages
- **WHEN** l'utilisateur touche l'engrenage de la barre
- **THEN** l'écran Réglages s'affiche et l'engrenage devient l'entrée active

### Requirement: Barre de navigation conforme à la maquette
La barre du bas SHALL reprendre le composant Figma « Navbar States » : l'entrée active est
dessinée dans un rond qui dépasse de la barre, posé dans une encoche ; les deux autres entrées
sont de simples icônes. Chaque entrée SHALL avoir une description lisible par TalkBack et une
zone de toucher d'au moins 48 dp.

#### Scenario: Une seule entrée active
- **WHEN** n'importe quelle destination est affichée
- **THEN** exactement une entrée de la barre est mise en évidence, celle de cette destination

#### Scenario: Accessibilité
- **WHEN** TalkBack parcourt la barre
- **THEN** il annonce « Accueil », « Kids Zone » et « Réglages », et l'entrée active est signalée comme sélectionnée

### Requirement: Couleurs selon l'univers
La barre SHALL prendre les couleurs de l'univers de l'écran affiché : Consultation pour l'Accueil
et les Réglages, Kids pour la Kids Zone.

#### Scenario: Barre dans la Kids Zone
- **WHEN** la Kids Zone est affichée
- **THEN** la barre et l'écran utilisent la palette Kids (fond prune, accents corail)

### Requirement: Retour Android
Le bouton Retour SHALL ramener à l'Accueil depuis Kids Zone ou Réglages, et quitter l'app depuis
l'Accueil. Toucher l'entrée déjà active MUST NOT empiler un nouvel écran.

#### Scenario: Retour depuis les réglages
- **WHEN** l'utilisateur est dans Réglages et appuie sur Retour
- **THEN** l'Accueil s'affiche

#### Scenario: Retouche de l'onglet actif
- **WHEN** l'utilisateur touche trois fois l'engrenage puis appuie une fois sur Retour
- **THEN** l'Accueil s'affiche

### Requirement: Conversation conservée
Changer de destination MUST NOT effacer la consultation en cours.

#### Scenario: Aller-retour pendant une consultation
- **WHEN** une réponse de l'IA est affichée, que l'utilisateur va dans Réglages puis revient à l'Accueil
- **THEN** la question, la réponse et les articles sont toujours affichés

#### Scenario: Question en cours de saisie
- **WHEN** l'utilisateur a commencé à taper une question, va dans la Kids Zone puis revient à l'Accueil
- **THEN** le texte tapé est toujours dans le champ de saisie

### Requirement: Écrans d'attente
Tant que leurs US ne sont pas livrées, Kids Zone (US-16) et Réglages (US-23) SHALL afficher un
écran d'attente avec la mascotte et un court texte, sans bouton mort.

#### Scenario: Kids Zone pas encore faite
- **WHEN** l'utilisateur ouvre la Kids Zone
- **THEN** il voit la mascotte et un texte « Bientôt ici : la Kids Zone ! »
