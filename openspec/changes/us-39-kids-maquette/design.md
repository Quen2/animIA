## Couleurs par rôle

Chaque jeu garde une palette `AnimIAColors` ; les rôles restent les mêmes pour que les écrans de jeu suivent sans changement :

| Rôle | Quiz | Memory | Cherche |
|---|---|---|---|
| `background` (page) | `#F3A18A` | `#B3ECF2` | `#FDD2A7` |
| `primary` (carré, barre) | `#610A3C` | `#4B5674` | `#D2A370` |
| `accent` (titre) | `#C37071` | `#637991` | `#F5C99D` |
| `text` (texte sur la page) | `#610A3C` | `#3A4360` | `#5C3A17` |
| `pale` (texte sur le carré) | `#FFFFFF` | `#FFFFFF` | `#3B250E` |
| `action` (JOUER dans le carré) | `#F3A18A` | `#B3ECF2` | `#FDD2A7` |

Le sable `#D2A370` est trop clair pour du texte blanc : le texte du carré savane est brun foncé.
Le titre « KIDS ZONE » garde la couleur de la maquette avec une ombre décalée dans la couleur du carré : c'est un titre décoratif en très grand corps, et l'ombre le détache de la page.

## Carré

`Row` : colonne de languettes (largeur 44 dp, texte tourné de −90°) collée au carré arrondi 28 dp. La languette choisie dépasse de 6 dp et prend la couleur exacte du carré ; les autres sont dans la couleur de leur propre jeu. JOUER est posé en bas à droite du carré, par-dessus l'aperçu.

## Barre d'état

`isAppearanceLightStatusBars` suit la page affichée (`current == KIDS_ZONE`).
