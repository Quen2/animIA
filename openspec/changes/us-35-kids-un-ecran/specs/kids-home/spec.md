## ADDED Requirements

### Requirement: Accueil sur un écran
L'accueil de la Kids Zone SHALL afficher sans défilement le titre, le carré du jeu, le bouton JOUER et
la bulle Fun Fact, sur un téléphone de 6 pouces (412 × 915 dp).

#### Scenario: Ouverture
- **WHEN** l'enfant ouvre la Kids Zone
- **THEN** tous les éléments sont visibles sans défiler, au-dessus de la barre de navigation

### Requirement: Un onglet par jeu
Le carré SHALL porter un onglet par jeu (Quiz, Memory, Cherche et trouve). Toucher un onglet ou glisser
horizontalement sur le carré SHALL sélectionner un jeu. JOUER SHALL lancer le jeu sélectionné.

#### Scenario: Choisir Memory
- **WHEN** l'enfant touche l'onglet « Memory »
- **THEN** l'onglet devient actif, l'aperçu montre le décor de neige, et JOUER lance le Memory

#### Scenario: Glisser sur le carré
- **WHEN** l'enfant glisse de droite à gauche sur le carré depuis « Quiz »
- **THEN** l'onglet « Memory » devient actif

### Requirement: Thème par jeu
Chaque jeu SHALL avoir son thème : Quiz = forêt, Memory = neige, Cherche et trouve = savane. Le fond
de la page, le carré, la barre de navigation et l'écran du jeu SHALL prendre ce thème. Les textes
SHALL garder un contraste d'au moins 4,5:1.

#### Scenario: Changement de thème
- **WHEN** l'enfant passe de « Quiz » à « Cherche et trouve »
- **THEN** le fond passe progressivement du vert au brun chaud, ainsi que la barre de navigation

#### Scenario: Thème dans le jeu
- **WHEN** l'enfant lance le Memory
- **THEN** l'écran du Memory est au thème neige

### Requirement: Animations
L'accueil SHALL animer : la transition de couleur entre thèmes, le glissement de l'aperçu, le bouton
JOUER (pulsation douce), le titre (léger balancement) et le changement de Fun Fact (fondu). Ces
animations SHALL être coupées si « Supprimer les animations » est actif.

#### Scenario: Animations supprimées
- **WHEN** l'échelle d'animation du système vaut 0
- **THEN** le bouton JOUER et le titre sont immobiles

### Requirement: Jeux sur un écran
Les écrans de jeu (Quiz, Memory, Cherche et trouve) SHALL tenir sur un écran sans défilement.

#### Scenario: Memory
- **WHEN** une partie de Memory est en cours
- **THEN** les 12 cartes, le compteur et le titre sont visibles sans défiler
