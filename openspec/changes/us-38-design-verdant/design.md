## Décisions

1. Nouveaux rôles `line` et `lineStrong` dans `AnimIAColors` (défaut : transparent pour Kids).
2. `ui/components/Verdant.kt` regroupe les briques du skill : `VerdantRadius` (12/20/32),
   `Modifier.surfaceCard()`, `GlassChip`, `TwoToneText`. Les écrans n'ont plus de rayon ni de couleur
   de carte en dur.
3. Inter Tight 400/500 instanciée depuis la police variable Google Fonts (OFL, licence dans
   `docs/licences/`). La consultation l'utilise pour title/subtitle/description ; le logotype et les
   jeux gardent Rubik.
4. La barre d'onglets garde sa forme (US-33) et gagne le filet `lineStrong` du verre.
