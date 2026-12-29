- [x] 1.1 Palettes claires de la maquette ; test de contraste par palette.
- [x] 1.2 Carré à languettes latérales avec JOUER dedans ; glisser conservé.
- [x] 1.3 Bulle Fun Fact à contour, titre à ombre, barre dans la couleur du carré.
- [x] 1.4 Icônes de la barre d'état foncées sur la Kids Zone.
- [x] 1.5 Écrans de jeu vérifiés sur fond clair.
- [x] 1.6 Build, tests, captures des 3 thèmes et des 3 jeux dans l'émulateur.

## Notes de réalisation

- Contrastes vérifiés par un test pour les 3 thèmes : texte sur la page de 6,4 à 7,5:1, texte sur le carré de 6,3 à 13:1.
- Titre « KIDS ZONE » : couleur de la maquette avec une ombre pleine dans la couleur du texte. Avec une ombre couleur carré, le sable de la savane sur fond pêche était presque invisible.
- Languettes : texte tourné avec une mise en page qui échange largeur et hauteur, sinon « Memory » était coupé.
- `KidsButton` prend la couleur du carré par défaut (boutons posés sur la page dans les jeux) ; dans le carré, JOUER prend la couleur de la page.
- Écrans de jeu : les textes blancs passent sur la couleur `text` du thème ; les réponses du quiz sont des cartes claires.
- Illustrations de la maquette toujours absentes (quota Figma) : le décor garde ses photos.
