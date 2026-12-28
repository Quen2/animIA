- [x] 1.1 Domaine : `SavedConsultation`, `ConsultationKind`, port `ConsultationHistory`.
- [x] 1.2 `JsonFileConsultationHistory` + tests (enregistrer, mettre à jour, ordre, supprimer, tout effacer, fichier illisible, relecture).
- [x] 1.3 `ChatViewModel` : enregistrement après réponse, `restore`.
- [x] 1.4 `HistoryViewModel` + `HistoryScreen` (sections, cartes, supprimer, tout effacer, vide).
- [x] 1.5 Bouton « Historique » sur l'accueil ; branchement dans `ChatScreen`.
- [x] 1.6 Build + tests ; émulateur : question → historique → rouvrir → supprimer → redémarrage.

## Notes de réalisation (2026-12-28)
- Émulateur : bouton « Historique » sur l'accueil → historique vide (message) ; question sur le
  renard → carte dans « Recherche » ; toucher la carte → fil, réponse et 30 articles réaffichés ;
  appli tuée et relancée → carte toujours là ; « Supprimer » → carte retirée ; « Tout effacer » →
  « Annuler » garde tout, « Effacer » vide (`history.json` = `[]`). 28 tests OK (5 nouveaux).
- Vu en testant, laissé pour US-32 : le titre de la carte est le nom anglais (« red fox ») pour une
  question écrite (défaut connu du nom de l'animal) ; une vignette Wikipédia peut mettre un moment
  à s'afficher.
