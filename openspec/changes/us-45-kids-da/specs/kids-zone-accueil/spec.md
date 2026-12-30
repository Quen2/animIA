## ADDED Requirements

### Requirement: Décor en arrière-plan
L'accueil de la Kids Zone SHALL afficher le décor du jeu choisi (ciel, sol, particules) sur toute la page, derrière le titre, le carré et le Fun Fact, sous un voile de la couleur du jeu.

#### Scenario: Changer de jeu change le fond
- **WHEN** l'utilisateur choisit la languette Memory
- **THEN** le fond de toute la page passe au décor de neige, teinté de cyan

#### Scenario: Animations réduites
- **WHEN** les animations sont désactivées dans les réglages Android
- **THEN** le décor reste affiché, sans particules qui bougent

### Requirement: Aperçu du jeu dans le carré
Le carré SHALL montrer un aperçu fixe du jeu choisi à la place des animaux ronds : une question à trois noms pour le Quiz, une grille de cartes avec une paire retournée pour le Memory, une consigne et trois animaux pour Cherche et trouve.

#### Scenario: Aperçu du Quiz
- **WHEN** la languette Quiz est choisie
- **THEN** le carré montre une photo d'animal et trois noms, dont le bon est coché

#### Scenario: L'aperçu ne lance pas le jeu
- **WHEN** l'utilisateur touche l'aperçu
- **THEN** rien ne se lance ; seul « Jouer ↗ » démarre le jeu

#### Scenario: Glisser sur le carré
- **WHEN** l'utilisateur glisse le doigt horizontalement sur le carré
- **THEN** le jeu suivant ou précédent est choisi, comme avant

### Requirement: Direction artistique de la partie adulte
L'accueil et les jeux de la Kids Zone SHALL utiliser la police Inter Tight, une pastille « • Kids Zone », un titre en deux tons, des cartes arrondies à filet fin et un bouton pilule « Jouer ↗ », dans les couleurs du jeu choisi. Tout SHALL tenir sur un écran sans défiler, y compris avec le texte agrandi à 160 %.

#### Scenario: Tout tient sur un écran
- **WHEN** l'accueil Kids Zone est affiché avec le texte système à 160 %
- **THEN** le titre, le carré, le bouton Jouer et le Fun Fact sont visibles sans défiler

#### Scenario: Fun Fact
- **WHEN** l'utilisateur touche la carte Fun Fact
- **THEN** une nouvelle anecdote s'affiche, avec la petite chenille à côté
