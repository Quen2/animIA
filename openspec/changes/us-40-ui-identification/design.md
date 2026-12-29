## Accueil

`IdentifyHero` : `Row` de deux tuiles (poids égal, 104 dp de haut) icône 32 dp au-dessus du libellé ; « Photo » pleine blanche, « Cri » en verre. Dessous, deux pilules « Galerie » et « Voix ». Libellés sur une ligne (`maxLines = 1`, `softWrap = false`).

## Conversation

`Composer` : `Row` [IconButton « + » avec `DropdownMenu`] [champ, poids 1] [IconButton micro]. Le bouton Envoyer reste dans le champ quand il y a du texte.

## Réponse

Boutons sous la réponse dans un `FlowRow` ; marge gauche réduite à celle de la bulle.

## Vérification

Émulateur avec `settings put system font_scale 1.3`.
