## 1. Images
- [x] 1.1 Recadrer en portrait et compresser les trois photos en WebP dans `res/drawable-nodpi`

## 2. Décor
- [x] 2.1 `DecorBackground` : photo + zoom/glissement lents + halo de lumière (fixe si animations supprimées)
- [x] 2.2 Particules : poussières dorées pour la savane (à la place des nuages), tests mis à jour
- [x] 2.3 Voile de l'accueil Kids Zone allégé au centre

## 3. Crédits et vérification
- [x] 3.1 Crédits dans Réglages → Sources
- [x] 3.2 Tests JVM + tests d'interface
- [x] 3.3 Vérifier dans l'émulateur : 3 milieux, Cherche et trouve, texte à 160 %, animations supprimées

## Notes de réalisation
- Photos : forêt 272 Ko, neige 230 Ko, savane 147 Ko (WebP 800×1600, recadrage portrait).
- Zoom 1,06 → 1,16 en 24 s et glissement en 31 s, aller-retour ; le glissement reste dans la marge du zoom.
- Halo de lumière (mode Screen) qui respire en 5 s ; 4 rayons de soleil dans la forêt.
- Savane : 22 poussières dorées qui montent et scintillent, à la place des 2 nuages dessinés.
- Voile allégé (0,72 en haut, transparent au centre, 0,45 en bas), particules au-dessus du voile,
  carte du jeu à 88 % d'opacité pour laisser deviner la photo.
- Vérifié dans l'émulateur : 3 milieux, Cherche et trouve, texte à 160 %, animations supprimées (photo fixe,
  sans particules). 113 tests JVM et 9 tests d'interface OK.
