- [x] 1.1 `photoUrl` choisie pour les 18 animaux + test (https, pas de carte).
- [x] 1.2 `KidsPhotos` (choisie puis Wikipédia) utilisé par le décor, les jeux et Cherche et trouve.
- [x] 1.3 Memory : deux photos identiques par paire, nom affiché une fois trouvée ; tests mis à jour.
- [x] 1.4 Build + tests ; émulateur : photos des 3 décors, une partie de Memory, captures.

## Notes de réalisation (2026-12-29)
- Émulateur : décors forêt et savane avec les photos choisies (l'autruche est une vraie photo) ;
  Memory avec deux photos identiques par paire et le nom affiché sous la paire trouvée. 105 tests JVM OK.
- Ajout imprévu : port `NetworkStatus` (+ permission ACCESS_NETWORK_STATE). Les photos choisies ne
  passent plus par Wikipédia avant la partie : sans ce contrôle, Quiz et Memory hors ligne auraient
  affiché des cartes vides au lieu du message « Il faut internet ».
