## 1. Fond et haut de page
- [x] 1.1 Décor du jeu choisi en fond de toute la page, voile de la couleur du jeu
- [x] 1.2 Pastille « • Kids Zone » et titre en deux tons (Inter Tight)

## 2. Carré du jeu
- [x] 2.1 Carte arrondie à filet fin, languettes à gauche gardées
- [x] 2.2 Aperçus Quiz, Memory, Cherche et trouve avec les photos de la banque
- [x] 2.3 Bouton pilule « Jouer ↗ » ; glisser change toujours de jeu

## 3. Fun Fact et police
- [x] 3.1 Carte Fun Fact à filet avec la petite chenille
- [x] 3.2 Police Inter Tight dans toute la Kids Zone

## 4. Vérification
- [x] 4.1 Tests unitaires et d'interface
- [x] 4.2 Émulateur : 3 jeux, glisser, texte à 160 %, animations désactivées

## Notes de réalisation
- Les animaux ronds touchables et leur nom prononcé disparaissent de l accueil avec l ancien décor (DecorStage et DecorViewModel supprimés) : le décor n est plus qu un fond.
- Voile dégradé (85 % puis 15 % puis 70 %) : le décor se voit au milieu, le titre et le Fun Fact restent lisibles.
- Trouvé en vérifiant : l IA a renvoyé une anecdote cassée (« L arc (Need correct)L arc… »). Le garde-fou refuse maintenant retours à la ligne, parenthèses, Markdown, notes en anglais et phrases inachevées (test ajouté).
- Vérifié dans l émulateur : 3 jeux, texte à 160 % sans défilement, lancement du Quiz ; 113 tests JVM et 9 tests d interface OK.
