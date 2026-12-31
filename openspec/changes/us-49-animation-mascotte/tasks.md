## 1. Dessin
- [x] 1.1 Groupes nommés dans `mascot.xml`, rendu identique vérifié

## 2. Animation
- [x] 2.1 `MascotRig` : calques corps, tête, lunettes, yeux, bouche, reflets ; tests
- [x] 2.2 Rendu par `RenderVectorGroup` avec surcharges par groupe ; transitions et toucher
- [x] 2.3 Brief Rive mis à jour (calques parallèles)

## 3. Vérification
- [x] 3.1 Tests JVM + tests d'interface
- [x] 3.2 Émulateur : clignement, bouche, sauts, animations supprimées

## Notes de réalisation
- `mascot.xml` regroupé : 25 tracés, 8 noms ; rendu comparé à l'original : 0 pixel différent.
- `MascotRig` (pur) : corps, tête en retard de 70 ms, lunettes (rebond + remontée toutes les ~7 s),
  clignement par case de 3,6 s (30 % de doubles), bouche à syllabes avec pauses, reflets toutes les ~5 s.
- Les tests ont trouvé une respiration qui changeait le volume de 1 % : corrigé (largeur = 1 / hauteur).
- Rendu : `rememberVectorPainter` + `RenderVectorGroup` avec une surcharge par groupe ; transitions de 0,3 s.
- Vérifié : vidéo de 8 s dans l'émulateur (clignement, tête, reflets), fixe sans animations (0 pixel).
  126 tests JVM et 9 tests d'interface OK.
