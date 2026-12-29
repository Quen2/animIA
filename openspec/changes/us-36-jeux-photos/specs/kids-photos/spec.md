## ADDED Requirements

### Requirement: Photos nettes choisies
Chaque animal de la Kids Zone SHALL avoir une photo choisie à la main (animal entier, net, bien
visible, pas de carte ni de schéma). Si elle ne peut pas être utilisée, l'appli SHALL se rabattre
sur la photo Wikipédia.

#### Scenario: Photo de l'autruche
- **WHEN** l'autruche apparaît dans un jeu
- **THEN** c'est une photo d'autruches, jamais une carte de répartition

#### Scenario: Toutes les photos choisies
- **WHEN** on liste les 18 animaux
- **THEN** chacun a une adresse de photo Wikimedia en https, sans « map », « range » ni « .svg »

### Requirement: Memory à photos identiques
Le Memory SHALL former chaque paire de deux cartes portant la même photo. Une fois la paire trouvée,
le nom de l'animal SHALL s'afficher sur les cartes.

#### Scenario: Paire trouvée
- **WHEN** l'enfant retourne deux cartes avec la photo du lion
- **THEN** la paire reste visible, encadrée de vert, avec le mot « Lion »

#### Scenario: Deux photos différentes
- **WHEN** l'enfant retourne la photo du lion puis celle du zèbre
- **THEN** les deux cartes se recachent après environ une seconde
