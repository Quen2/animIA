## ADDED Requirements

### Requirement: Thème clair par jeu
La Kids Zone SHALL afficher, pour le jeu sélectionné, la couleur de page, la couleur du carré et la couleur du titre de la maquette, et SHALL passer d'un thème à l'autre en fondu.

#### Scenario: Choisir le Memory
- **WHEN** l'enfant touche la languette « Memory »
- **THEN** la page devient cyan `#B3ECF2`, le carré ardoise `#4B5674` et la barre de navigation ardoise

#### Scenario: Textes lisibles
- **WHEN** un texte courant est posé sur la page ou dans le carré
- **THEN** son contraste avec le fond est d'au moins 4,5:1

### Requirement: Carré à languettes latérales
Le carré du jeu SHALL porter une languette par jeu, empilées sur son côté gauche, et SHALL contenir l'aperçu du décor et le bouton JOUER.

#### Scenario: Languette sélectionnée
- **WHEN** une languette est touchée
- **THEN** elle est annoncée comme sélectionnée, le carré prend la couleur de son jeu et l'aperçu glisse vers le nouveau décor

#### Scenario: Glisser sur le carré
- **WHEN** l'enfant glisse horizontalement sur l'aperçu
- **THEN** le jeu suivant ou précédent est sélectionné

#### Scenario: Lancer le jeu
- **WHEN** l'enfant touche JOUER dans le carré
- **THEN** le jeu sélectionné démarre

### Requirement: Bulle Fun Fact à contour
La bulle FUN FACT SHALL avoir un contour dans la couleur du carré et SHALL rester touchable pour obtenir une nouvelle anecdote.

#### Scenario: Nouvelle anecdote
- **WHEN** l'enfant touche la bulle
- **THEN** une nouvelle anecdote remplace l'ancienne en fondu

### Requirement: Barre d'état adaptée
Les icônes de la barre d'état SHALL être foncées sur les pages claires de la Kids Zone et claires sur les pages sombres de la consultation.

#### Scenario: Aller dans la Kids Zone
- **WHEN** la page Kids Zone devient la page affichée
- **THEN** l'heure et la batterie s'affichent en foncé
