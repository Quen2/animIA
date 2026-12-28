## Context

- Le thème actuel (`ui/theme/Color.kt`, `Theme.kt`) a 8 constantes vertes provisoires, utilisées
  directement dans 9 fichiers (`GreenPrimary` à lui seul 26 fois). Le mode sombre est un brouillon.
- La source de vérité est la page Figma « Charte graphique » (nœud `238:469`). Ses **variables**
  Figma donnent les couleurs et les styles de texte. Attention : certains libellés écrits sous les
  pastilles sont faux (ex. « #F48667 » sous la pastille prune `#610A3C`). Les couleurs ont été
  vérifiées en mesurant les pastilles : elles correspondent aux variables, pas aux libellés.
- Composants Figma concernés : « Dialog component » (`219:176`), « article card » (`317:2130`),
  « histo card » (`267:1759`), « Boutton » (`328:4694`), « Mascotte » (`231:34`).

## Goals / Non-Goals

**Goals :**
- Des couleurs et polices **nommées par rôle** (fond, accent, titre…), pas par teinte, pour que la
  Kids Zone réutilise les mêmes composants avec une autre palette.
- Des composants sans état ni logique, prévisualisables (`@Preview`) seuls.

**Non-Goals :**
- Refaire la mise en page des écrans (accueil, chat, articles…) : c'est le travail de US-04, US-05,
  US-09, US-11, US-13. Ici on change seulement leurs couleurs.
- La barre de navigation « Navbar States » : US-22.
- Le mode sombre : la maquette n'en a pas. L'app reste en clair, même si le téléphone est en sombre.
- Les décors de la Kids Zone (arbres, neige, animaux) : US-17 et US-20.

## Decisions

### 1. Jetons par rôle + `CompositionLocal`, au-dessus de Material 3
`AnimIAColors` (fond, fondSecondaire, accent, accentClair, accentPâle, surface, neutre, texte…) et
`AnimIATypography` (titreApp, titre, sousTitre, description, jeu) sont deux classes de données.
`AnimIATheme(univers = Univers.CONSULTATION | Univers.KIDS)` fournit l'une ou l'autre instance par
`CompositionLocal`, **et** remplit le `MaterialTheme` (colorScheme + typography) pour que les
composants Material (TextField, Snackbar…) suivent aussi.
- *Alternative* : seulement `MaterialTheme.colorScheme`. Rejetée : ses rôles (`primary`,
  `tertiaryContainer`…) ne collent pas à la charte, et on se retrouverait à deviner lequel vaut
  « Fun fact ».
- *Alternative* : garder des constantes globales. Rejetée : la Kids Zone devrait passer ses
  couleurs à la main à chaque composant (contraire à l'OCP).

### 2. Polices embarquées dans `res/font/`
Rubik, Josefin Sans (licence OFL, Google Fonts) et Super Normal en fichiers `.ttf`. Roboto est la
police système d'Android : rien à embarquer.
- *Alternative* : polices téléchargeables (Google Fonts provider). Rejetée : dépend des services
  Google Play et d'internet au premier lancement, et Super Normal n'y est pas.

### 3. Mascotte exportée de Figma en vecteur
Export SVG du composant « Mascotte », converti en `VectorDrawable` (`res/drawable/mascot.xml`,
remplacé). Net à toutes les tailles et léger.
- *Alternative* : PNG en plusieurs densités. Rejetée : plus lourd, flou si agrandi.

### 4. Tailles de cartes en paramètre, pas en composants séparés
`ArticleCard(taille = Compacte | Moyenne | Depliee)` et `HistoryCard(...)` : une enum plutôt que
trois composants, car seule la limite de lignes (et le lien pour l'historique) change.

### 5. Migration des écrans par remplacement direct
Chaque usage de `GreenPrimary`, `GreenMist`… est remplacé par le rôle équivalent
(`AnimIATheme.colors.fond`, etc.) dans le même commit qui supprime `Color.kt`. Le compilateur
garantit qu'aucun usage n'est oublié.

## Risks / Trade-offs

- [Licence de Super Normal : police gratuite pour usage personnel, pas forcément redistribuable
  dans une app] → Vérifier sa licence avant de l'embarquer. Si elle ne le permet pas : Rubik
  ExtraBold pour l'interface de jeu (proche visuellement) et on prévient la designeuse.
- [Rendu des couleurs Material automatiques (ripple, désactivé) pas prévu par la charte] → On
  laisse les valeurs Material par défaut dérivées de nos couleurs. Ajustement si ça choque à l'œil.
- [L'export SVG de la mascotte peut contenir des effets non supportés par `VectorDrawable`
  (ombres, flous)] → Les retirer à la conversion. Si la mascotte en pâtit trop, repli PNG.

## Migration Plan

Pas de données ni de serveur : le changement part avec l'APK. Retour arrière = revert du merge.

## Open Questions

- Taille de texte de base de la description Consultation (11 sp) : petite sur téléphone. On
  applique la charte, et on remontera à la designeuse si c'est illisible à l'essai.
