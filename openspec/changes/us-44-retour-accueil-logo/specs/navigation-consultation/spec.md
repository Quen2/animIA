## ADDED Requirements

### Requirement: Retour à l'accueil depuis une conversation
Pendant une conversation, l'écran SHALL proposer un bouton « ← Accueil » visible en haut de l'écran, et la touche Retour d'Android SHALL ramener à l'accueil au lieu de quitter l'application.

#### Scenario: Bouton Accueil
- **WHEN** une question a reçu sa réponse et l'utilisateur touche « ← Accueil »
- **THEN** l'accueil s'affiche avec les tuiles Photo, Galerie, Voix et Cri
- **AND** la conversation reste dans l'historique

#### Scenario: Touche Retour pendant une conversation
- **WHEN** une conversation est affichée et l'utilisateur appuie sur Retour (clavier fermé)
- **THEN** l'accueil s'affiche et l'application reste ouverte

#### Scenario: Touche Retour depuis l'accueil
- **WHEN** l'accueil est affiché sans conversation et l'utilisateur appuie sur Retour
- **THEN** l'application se ferme, comme avant

### Requirement: Logo d'origine
L'icône de l'application SHALL être celle d'avant US-43 (premier plan et fond).

#### Scenario: Écran d'accueil du téléphone
- **WHEN** l'application est installée
- **THEN** l'icône affichée est le logo d'origine, pas la chenille sur fond sombre
