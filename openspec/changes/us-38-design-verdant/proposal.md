## Why

Ylian (2026-12-29) : « utilise mon skill kobo design pour créer le skill associé, puis utilise le
skill pour mettre en place le design sur toute l'app ». Le skill Kōbō `verdant-dusk-field` a été
créé à partir du shot Agroverde (dépôt kobo-design-skills, commit 96e7ad3). US-33/34/37 avaient
repris l'idée « à l'œil » ; il faut maintenant appliquer les tokens et composants **mesurés** du
skill, partout, de façon cohérente.

## What Changes

- **Tokens du skill** dans `AnimIAColors.Consultation` : fond `#141611`, cartes `#1A1F19`, pilule
  sombre `#232822`, texte `#F4F5F1`, secondaire `#8A8D86`, légende sur photo `#B5B8B1`, filets blancs
  à 7 % et 14 %, étoile `#E99C00`. Rayons 12 / 20 / 32 dp, espacements base 8 dp.
- **Police Inter Tight** (OFL) pour la consultation : titres en 500 serrés (−3 %), texte en 400.
- **Composants du skill** : carte surface à filet (`surfaceCard`), pastille de verre « • texte »
  (`GlassChip`), titre en deux tons (`TwoToneText`), barre d'onglets en pilule de verre à filet.
- **Écrans** : accueil (pastille + titre deux tons), réponse, liste et détail d'article (photo
  plein cadre fondue dans le fond), historique, réglages, tutoriel — tous en cartes surface à filet
  et pilules blanches ↗.

La Kids Zone garde sa propre maquette colorée (traitée à part, US-39).

## Capabilities

### New Capabilities
- `verdant-design`: application du skill verdant-dusk-field à la partie consultation.

## Impact

`AnimIAColors`, `AnimIATypography`, `res/font/inter_tight_*`, nouveau `ui/components/Verdant.kt`,
`ConsultationHome`, `AnswerCard`, `ArticlesPage`, `ArticleDetailScreen`, `HistoryScreen`,
`SettingsScreen`, `AnimIABottomBar`, `docs/licences/`.
