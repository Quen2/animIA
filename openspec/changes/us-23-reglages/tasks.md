- [x] 1.1 `SettingsScreen` : autorisations (état relu au retour, bouton « Gérer ») et « À propos ».
- [x] 1.2 Route « Réglages » branchée à la place de l'écran d'attente.
- [x] 1.3 Build + tests ; émulateur : refuser le micro → « Non autorisé » ; « Gérer » → réglages ;
      l'autoriser → « Autorisé » au retour.

## Notes de réalisation (2026-12-28)
- Émulateur : micro retiré → « Micro : Non autorisé » ; « Gérer » → page de l'appli dans les
  réglages du téléphone ; micro accordé puis Retour → « Autorisé ». Carte « À propos » avec
  « Version 0.1.0 » et les sources. 28 tests OK.
- Refacto : l'habillage forêt + grand titre est extrait de l'historique dans
  `ui/components/ForestPage.kt`, partagé par l'historique et les réglages.
