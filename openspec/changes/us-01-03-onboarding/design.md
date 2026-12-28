## Décisions

1. **SharedPreferences plutôt que DataStore** : un seul booléen, lu au démarrage ; DataStore
   ajouterait une dépendance et une lecture asynchrone (écran vide le temps de lire). Le backlog
   accepte les deux. Port `OnboardingStore` dans le domaine, adaptateur `SharedPrefsOnboardingStore`.
2. **Logique testable** : `OnboardingFlow` (étape courante, `next()`, `isLast`, `visibleSteps`),
   sans Android, testée sur la JVM.
3. **Affichage** : `AnimIAApp` montre `OnboardingScreen` à la place du `NavHost` et de la barre
   quand `showOnboarding` est vrai (initialisé depuis le port ; « Revoir le tutoriel » le remet à
   vrai). Pas de route : rien à empiler, et Retour pendant le tutoriel quitte l'appli comme sur
   l'accueil.
4. **Bulles** : composant `DialogBubble` de la charte (US-24), variante claire pour les anciennes,
   foncée pour la nouvelle ; apparition en fondu.
5. **Textes** : les bulles Figma contiennent « Dialog » (textes provisoires) ; les textes de la spec
   sont à valider avec l'équipe.
6. Pas d'écran de démarrage séparé (US-01) : la première étape du tutoriel en tient lieu (logo,
   forêt, mascotte, bulle), comme « Intro - 4 » ; aux lancements suivants, l'écran de démarrage
   système d'Android suffit.
