## ADDED Requirements

### Requirement: Identification mise en avant
L'accueil SHALL présenter l'identification par photo et par cri comme actions principales, avant la saisie de texte.

#### Scenario: Ouvrir l'appli
- **WHEN** l'accueil s'affiche sans conversation
- **THEN** deux grandes tuiles « Photo » et « Cri » sont visibles, puis « Galerie » et « Voix », puis le champ de question

### Requirement: Saisie compacte pendant la conversation
Pendant une conversation, la zone de saisie SHALL tenir sur une ligne et SHALL donner accès à Photo, Galerie, Voix et Cri.

#### Scenario: Ajouter une photo en cours de conversation
- **WHEN** l'utilisateur touche « + »
- **THEN** un menu propose Photo, Galerie et Cri

#### Scenario: Dicter en cours de conversation
- **WHEN** l'utilisateur touche le micro
- **THEN** la dictée démarre et le micro devient « Arrêter la dictée »

### Requirement: Texte agrandi supporté
Avec une taille de texte système jusqu'à 160 %, aucun libellé de bouton SHALL être coupé en plein mot, et les boutons sous la réponse SHALL passer à la ligne plutôt que se compresser.

#### Scenario: Réponse détaillée avec texte agrandi
- **WHEN** l'utilisateur touche « Plus de détails » avec le texte système à 160 %
- **THEN** « Moins de détails » et « Articles (N) » restent lisibles sur une ou deux lignes

### Requirement: Clavier ouvert à l'accueil
Quand le clavier est ouvert à l'accueil, la chenille SHALL se cacher et le champ SHALL afficher le texte tapé en entier.

#### Scenario: Taper une question
- **WHEN** l'utilisateur tape « chien » dans le champ de l'accueil
- **THEN** le mot est entièrement visible et rien ne passe sous la barre d'état
