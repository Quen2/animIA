## ADDED Requirements

### Requirement: Nom de l'animal en français
Pour une question écrite, le nom affiché de l'animal SHALL être son nom commun en français quand
l'IA le fournit ; la recherche d'articles SHALL continuer d'utiliser le nom anglais et le nom latin.

#### Scenario: Question sur le renard
- **WHEN** l'utilisateur écrit « Parle-moi du renard roux »
- **THEN** l'en-tête affiche « renard roux » (et non « red fox ») et les articles portent sur *Vulpes vulpes*

### Requirement: Images légères
Les photos Wikipédia SHALL être chargées en miniature d'environ 640 px de large, pas en taille
originale, quand une miniature existe.

#### Scenario: Photo du renard
- **WHEN** la photo d'un animal est chargée
- **THEN** l'adresse utilisée est celle d'une miniature de 640 px

### Requirement: Bouton JOUER lisible
Le texte des boutons de la Kids Zone SHALL avoir un contraste d'au moins 4,5:1 avec leur fond.

#### Scenario: Bouton JOUER
- **WHEN** le bouton JOUER s'affiche
- **THEN** son texte est prune foncé sur fond corail

### Requirement: Transitions et clavier
Le changement d'onglet SHALL se faire en fondu. À l'ouverture du clavier dans le chat, le fil SHALL
défiler jusqu'au dernier message.

#### Scenario: Ouvrir le clavier
- **WHEN** l'utilisateur touche le champ de saisie sous une longue conversation
- **THEN** le dernier message reste visible au-dessus du clavier
