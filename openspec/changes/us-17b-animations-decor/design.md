## Décisions

1. **Calcul pur, dessin séparé** : `particleAt(seed, timeSec, kind)` renvoie la position relative
   (0..1), la taille et l'angle d'une particule ; pas d'état, donc testable sur la JVM et sans
   accumulation d'erreurs. Le dessin (`DecorParticles`) est un `Canvas` qui lit le temps d'une
   horloge `withFrameNanos`.
2. **Peu de particules** : 24 flocons, 8 feuilles, 2 nuages : aucun impact visible sur la fluidité.
3. **Boucle** : position = (départ + vitesse × temps) modulo 1, plus une oscillation sinus.
4. **Respiration** : `rememberInfiniteTransition` sur le décalage vertical du médaillon, phase
   dépendant de l'index de l'animal.
5. **Accessibilité** : `Settings.Global.ANIMATOR_DURATION_SCALE == 0` → animations coupées
   (`rememberAnimationsEnabled()`). Le `Canvas` n'a pas de `pointerInput` : les touchers passent.
