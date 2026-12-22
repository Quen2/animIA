## Why

L'app utilise aujourd'hui une palette verte provisoire (`GreenPrimary`, `GreenMist`…) et la police
système, très loin de la maquette Figma. Tous les écrans à venir (accueil, articles, historique,
Kids Zone) réutilisent les mêmes couleurs, polices et composants : il faut les poser **avant**
d'attaquer ces écrans, sinon chaque écran réinventera sa propre version (US-24, priorité 🟠,
bloquante pour l'étape 2 du plan).

## What Changes

- Remplacer la palette provisoire par les couleurs de la page Figma « Charte graphique » :
  une palette **Consultation** (verts + crème) et une palette **Kids Zone** (prune, bleu ardoise,
  pêche, corail, cyan).
- Ajouter les polices de la charte : Roboto (textes Consultation), Rubik ExtraBold (titre « AnimIA »),
  Josefin Sans (textes Kids Zone), Super Normal (interface de jeu Kids Zone).
- Exposer deux thèmes : le thème Consultation (par défaut) et le thème Kids Zone, qu'un écran
  choisit en entier.
- Créer les composants partagés de la maquette : bulle de dialogue (2 variantes), carte article
  (3 tailles), carte historique (3 tailles), bouton Kids Zone.
- Remplacer l'illustration de la mascotte par la chenille à lunettes de la maquette.
- Faire migrer les écrans existants (consultation) vers les nouvelles couleurs, sans changer leur
  disposition : la mise en page Figma de chaque écran reste le travail de son US (US-04, US-05…).
- **BREAKING** (interne) : suppression des constantes `GreenPrimary`, `GreenMist`, `GreenAccent`,
  `GreenSurface`, `GreenDark`, `CardBg`, `TextPrimary`, `TextMuted`.

## Capabilities

### New Capabilities
- `design-system`: couleurs, polices, thèmes et composants visuels partagés par tous les écrans,
  conformes à la charte graphique de la maquette.

### Modified Capabilities
Aucune (pas encore de spec existante).

## Impact

- Code : `ui/theme/` (réécrit), `ui/components/` (nouveaux composants, `ArticleCard` et `Mascot`
  refaits), écrans `ui/consultation/` et `ui/navigation/` (changement de couleurs seulement).
- Ressources : `res/font/` (nouveau), `res/drawable/mascot.xml` remplacé.
- Aucune dépendance Gradle ajoutée (polices embarquées dans l'APK).
- Aucun impact sur `domain/` ni `data/`.

## New Terms

- **Univers Consultation** : l'ensemble des écrans du « Shazam des animaux » (accueil, chat,
  articles, historique, réglages), en vert et crème. Nommé dans la maquette (« Colors »).
- **Univers Kids Zone** : l'ensemble des écrans du jeu pour enfants, avec sa propre palette et ses
  propres polices. Nommé dans la maquette (« Colors Kids », « Fonts Kids »).
- **Bulle de dialogue** : encadré arrondi avec une pointe, par lequel la mascotte parle
  (composant Figma « Dialog component »).
- **Carte article** / **Carte historique** : composants Figma « article card » et « histo card ».
