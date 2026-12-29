## ADDED Requirements

### Requirement: Menu des jeux
Toucher « JOUER » SHALL ouvrir le menu des jeux, qui propose « Reconnais l'animal » et « Memory des
animaux ». Toucher un jeu le lance ; Retour depuis un jeu ramène au menu, Retour depuis le menu
ramène à l'accueil Kids Zone.

#### Scenario: Choisir le Memory
- **WHEN** l'enfant touche « JOUER » puis « Memory des animaux »
- **THEN** le Memory s'ouvre avec 12 cartes face cachée

### Requirement: Paires photo et nom
Une partie SHALL compter 6 animaux différents de la banque, chacun avec une carte photo et une carte
nom, mélangées face cachée. Toucher une carte cachée la retourne. Quand deux cartes sont visibles :
si elles désignent le même animal, elles restent visibles ; sinon elles se recachent après environ
une seconde, pendant laquelle les autres cartes ne se retournent pas. Chaque paire de cartes
retournées compte un essai.

#### Scenario: Bonne paire
- **WHEN** l'enfant retourne la photo du lion puis la carte « Lion »
- **THEN** les deux cartes restent visibles et le compteur d'essais augmente de 1

#### Scenario: Mauvaise paire
- **WHEN** l'enfant retourne la photo du lion puis la carte « Girafe »
- **THEN** les deux cartes se recachent après environ une seconde

### Requirement: Fin de partie
Quand les 6 paires sont trouvées, l'écran SHALL afficher « Bravo, tu as trouvé les 6 paires en <n>
essais ! », « Rejouer » (nouvelle partie, nouveaux animaux) et « Retour ».

#### Scenario: Partie gagnée
- **WHEN** la dernière paire est trouvée
- **THEN** le message de fin avec le nombre d'essais s'affiche

### Requirement: Accessibilité des cartes
Une carte cachée SHALL être annoncée « Carte cachée <numéro> » ; une carte visible, par le nom de
l'animal (« Photo : lion » ou « Nom : lion »).

#### Scenario: TalkBack
- **WHEN** TalkBack lit une carte cachée
- **THEN** il annonce « Carte cachée » suivi de son numéro
