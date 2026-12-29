## ADDED Requirements

### Requirement: Contraste des textes
Tout texte de taille normale SHALL avoir un contraste d'au moins 4,5:1 avec son fond ; les grands
titres (≥ 18,7 sp en gras ou ≥ 24 sp) et les icônes SHALL avoir au moins 3:1. Les paires de couleurs
du thème SHALL être vérifiées par un test automatique.

#### Scenario: Bulle de l'utilisateur
- **WHEN** l'utilisateur envoie un message
- **THEN** le texte blanc de sa bulle a un contraste d'au moins 4,5:1 avec le fond de la bulle

#### Scenario: Lien vert sur fond crème
- **WHEN** l'écran Réglages affiche « Revoir le tutoriel »
- **THEN** ce texte a un contraste d'au moins 4,5:1 avec le fond

### Requirement: Zones de toucher
Tout élément touchable SHALL mesurer au moins 48 × 48 dp, sur tous les écrans de l'appli.

#### Scenario: Audit de l'émulateur
- **WHEN** on liste les éléments touchables de chaque écran (accueil, chat, article, historique,
  réglages, tutoriel, Kids Zone, menu des jeux, quiz, Memory, Cherche et trouve)
- **THEN** aucun ne fait moins de 48 dp de côté
