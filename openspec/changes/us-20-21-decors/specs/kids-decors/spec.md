## ADDED Requirements

### Requirement: Trois décors
L'accueil Kids Zone SHALL proposer trois décors — la forêt, la neige, la savane — chacun avec 3
animaux de son milieu tirés de la banque des jeux. Le décor affiché au départ est la forêt.

#### Scenario: Décor de départ
- **WHEN** l'enfant ouvre la Kids Zone
- **THEN** le décor « La forêt » s'affiche avec 3 animaux de la forêt

### Requirement: Changer de décor
Des flèches « Décor précédent » et « Décor suivant » SHALL faire passer d'un décor à l'autre, en
boucle (après la savane revient la forêt). Glisser le doigt horizontalement sur le décor SHALL
faire de même.

#### Scenario: Flèche suivante
- **WHEN** l'enfant touche « Décor suivant » depuis la forêt
- **THEN** le décor « La neige » s'affiche avec ses animaux

#### Scenario: Boucle
- **WHEN** l'enfant touche « Décor suivant » depuis la savane
- **THEN** le décor « La forêt » s'affiche

### Requirement: Toucher un animal
Toucher un animal SHALL le faire rebondir, afficher une bulle avec son nom précédé de l'article
(« Le renard roux », « L'écureuil roux », « La girafe ») et le prononcer avec la synthèse vocale
française. Chaque animal SHALL être un bouton annoncé par TalkBack (« Renard roux »).

#### Scenario: Toucher la girafe
- **WHEN** l'enfant touche la girafe dans la savane
- **THEN** la bulle « La girafe » s'affiche, la girafe rebondit et le nom est prononcé

#### Scenario: Pas de synthèse vocale
- **WHEN** le téléphone n'a pas de synthèse vocale française
- **THEN** la bulle s'affiche quand même, sans erreur

### Requirement: Photos indisponibles
Sans réseau, chaque animal SHALL s'afficher avec l'initiale de son nom dans son médaillon, et
rester touchable.

#### Scenario: Mode avion
- **WHEN** l'enfant ouvre la Kids Zone en mode avion
- **THEN** les médaillons affichent les initiales et le toucher fonctionne
