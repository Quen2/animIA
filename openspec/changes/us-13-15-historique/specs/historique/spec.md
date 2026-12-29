## ADDED Requirements

### Requirement: Enregistrement des consultations
Une consultation SHALL être enregistrée sur le téléphone dès sa première réponse de l'IA, puis mise
à jour à chaque nouvelle réponse (une seule entrée par consultation). Elle conserve le type
(« Photo » pour une photo ou un cri, « Recherche » pour une question), l'animal, le nom latin, la
photo de l'animal, les messages et les articles. Elle survit à la fermeture de l'appli.

#### Scenario: Après une question
- **WHEN** l'utilisateur demande « Parle-moi du renard roux » et reçoit une réponse
- **THEN** la section « Recherche » de l'historique contient une carte « Renard roux » (ou le nom
  trouvé) avec le début de la réponse

#### Scenario: Après redémarrage
- **WHEN** l'appli est fermée puis rouverte
- **THEN** l'historique contient toujours les consultations enregistrées

### Requirement: Écran Historique
L'accueil SHALL proposer un bouton « Historique » qui ouvre l'écran « Historique » : sections
« Photo » et « Recherche », cartes (photo, titre, extrait) défilant horizontalement, plus récentes
d'abord. Une section sans carte affiche « Rien pour l'instant. ». Si l'historique est entièrement
vide, l'écran affiche « Aucune consultation pour l'instant. Pose une question ou prends un animal en
photo ! ». Retour ramène à l'accueil.

#### Scenario: Historique vide
- **WHEN** aucune consultation n'a été enregistrée et l'utilisateur ouvre l'historique
- **THEN** le message « Aucune consultation pour l'instant… » s'affiche

### Requirement: Rouvrir une consultation
Toucher une carte SHALL rouvrir la consultation (messages, réponse, articles, en-tête de l'animal)
sans appel réseau ; une question posée ensuite continue cette même consultation.

#### Scenario: Revoir le renard
- **WHEN** l'utilisateur touche la carte « Renard roux »
- **THEN** le fil réaffiche la question, la réponse et les articles du renard

### Requirement: Supprimer
Chaque carte SHALL avoir un bouton « Supprimer » (zone de toucher d'au moins 48 dp) qui retire la
consultation. « Tout effacer » SHALL demander « Effacer tout l'historique ? » avec « Effacer » et
« Annuler » ; seul « Effacer » vide l'historique.

#### Scenario: Supprimer une carte
- **WHEN** l'utilisateur touche « Supprimer » sur la carte « Renard roux »
- **THEN** la carte disparaît et ne revient pas après redémarrage

#### Scenario: Annuler l'effacement
- **WHEN** l'utilisateur touche « Tout effacer » puis « Annuler »
- **THEN** l'historique est inchangé
