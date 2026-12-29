## ADDED Requirements

### Requirement: Tokens du skill
La partie consultation SHALL utiliser les couleurs, rayons et police du skill verdant-dusk-field, et
chaque paire texte/fond SHALL avoir un contraste d'au moins 4,5:1.

#### Scenario: Contraste
- **WHEN** le test de contraste parcourt les paires de la palette Consultation
- **THEN** texte/fond, texte/carte, secondaire/fond, secondaire/carte et texte de pilule/pilule passent 4,5:1

### Requirement: Cartes surface à filet
Les listes et encarts (réponse, articles, historique, réglages) SHALL être des cartes `#1A1F19`
arrondies à 20 dp avec un filet blanc à 7 %.

#### Scenario: Historique
- **WHEN** l'historique contient des consultations
- **THEN** chaque consultation est une carte surface à filet

### Requirement: Accueil au style du skill
L'accueil SHALL montrer une pastille de verre au-dessus d'un titre en deux tons (début blanc, fin
grise) en Inter Tight, au-dessus de la chenille et du champ de question.

#### Scenario: Ouverture
- **WHEN** l'utilisateur ouvre l'accueil
- **THEN** il voit la pastille « Shazam des animaux » et le titre « Quel animal veux-tu découvrir ? »
  dont « veux-tu découvrir ? » est en gris

### Requirement: Détail d'article plein cadre
Le détail d'un article SHALL ouvrir sur la photo de l'animal en plein cadre, fondue vers le fond, avec
le titre en blanc dessus et la pilule blanche « Lire sur PubMed ↗ ».

#### Scenario: Ouvrir un article
- **WHEN** l'utilisateur ouvre un article
- **THEN** la photo occupe le haut de l'écran et le titre français est posé dessus
