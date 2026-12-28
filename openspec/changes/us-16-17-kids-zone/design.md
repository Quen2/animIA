## Décisions

1. **Écran sans état métier** : `KidsZoneScreen(funFact, onPlay, onFunFactTap)` ; le contenu de la
   bulle et l'action de JOUER sont fournis par l'appelant, pour que US-18 et US-19 les branchent
   sans réécrire l'écran. En attendant, l'état local de `AnimIAApp` met « Les jeux arrivent
   bientôt ! » dans la bulle.
2. **Composants de la charte** : `KidsButton` (JOUER), `Mascot`, couleurs et typographie Kids.
   Bulle FUN FACT : fond `highlight` (#FAD29E), texte foncé (contraste suffisant).
3. **Barre d'état** : `WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars`
   selon l'univers, dans un `SideEffect` de `AnimIAApp`.
4. **Décor** : non dessiné à la main ; il attend l'export des illustrations Figma (US-20).
