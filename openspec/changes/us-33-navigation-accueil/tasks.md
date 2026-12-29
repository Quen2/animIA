- [x] 1.1 Palette Consultation sombre + `ContrastTest` mis à jour.
- [x] 1.2 `AnimIAApp` : pager Historique / Accueil / Kids Zone, Retour, glissement coupé clavier ouvert.
- [x] 1.3 Barre de navigation pilule translucide, Accueil au milieu.
- [x] 1.4 Réglages derrière la roue dentée, par-dessus.
- [x] 1.5 Accueil : sans titre, mascotte, champ sous la mascotte, 4 boutons nommés ; conversation sur la même page.
- [x] 1.6 Build + tests ; émulateur : glisser, onglets, Retour, réglages, saisie sur place, envoi, captures.

## Notes de réalisation (2026-12-29)
- Émulateur : glissement Accueil → Kids Zone ; onglet Historique ; Retour → Accueil puis sortie ;
  roue dentée → Réglages, Retour les ferme ; saisie sur place (mascotte et champ au-dessus du
  clavier) ; envoi → conversation sur la même page. 96 tests OK.
- `ForestPage` (Historique, Réglages) passe aussi sur le fond forêt assombri, titre blanc simple.
