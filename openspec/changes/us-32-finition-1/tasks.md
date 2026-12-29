- [x] 1.1 Nom français : extracteur, `AnimalNames.frenchName`, use case + test.
- [x] 1.2 Miniatures 960 px + test.
- [x] 1.3 Contraste `KidsButton`.
- [x] 1.4 Fondu entre onglets ; défilement à l'ouverture du clavier.
- [x] 1.5 Build + tests ; émulateur : question renard (nom français, articles), JOUER, onglets.

## Notes de réalisation (2026-12-29)
- Émulateur : « Parle-moi du renard roux » → en-tête « renard roux » / *Vulpes vulpes*, 30 articles
  sur le renard, photo en miniature 960 px ; JOUER en prune sur corail. 61 tests OK (3 nouveaux).
- Wikimedia n'accepte que des largeurs standard : 640 px renvoyait une erreur 400 (aucune photo ne
  se serait affichée) → 960 px, et l'originale si elle fait moins de 960 px (Wikimedia refuse
  d'agrandir).
- Reste pour la partie 2 : comparaison avec la maquette Figma, échelle d'espacements unique,
  illustrations des décors, réponses de l'IA encore souvent plus longues que 40 mots.
