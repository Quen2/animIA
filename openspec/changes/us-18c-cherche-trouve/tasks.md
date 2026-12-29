- [x] 1.1 `SeekGame` + tests (5 cibles distinctes, bon / mauvais toucher, essais, fin).
- [x] 1.2 `AnimalMedallion` réutilisable (rebond, tremblement) ; `SEEK_SPOTS`.
- [x] 1.3 `SeekViewModel` + `SeekScreen` ; menu et onglet Kids Zone.
- [x] 1.4 Build + tests ; émulateur : partie complète, mauvais animal, rejouer, mode avion.

## Notes de réalisation (2026-12-29)
- Émulateur : menu → « Cherche et trouve » → décor forêt, 6 animaux, « Trouve le hérisson » ;
  mauvais animal → « Non, c'est le renard roux. Cherche encore ! » ; partie finie → « Tu as trouvé
  les 5 animaux en 6 essais ! » ; mode avion + Rejouer → « Trouve le renne », bon animal → « Bravo ! »
  (photos venues du cache). 58 tests OK (4 nouveaux).
- `AnimalMedallion` partagé avec les décors (rebond au bon toucher, tremblement au mauvais).
