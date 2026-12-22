## Context

`MainActivity` affiche directement `ChatScreen`, qui dessine lui-même `AnimIABottomBar` (boutons
inactifs sauf le central). Le composant Figma « Navbar States » (nœud 267:1037) a trois variantes :
`Selected=Home`, `Selected=Explore` (globe) et `Selected=Settings`. La variante Settings est dessinée
aux couleurs Kids (barre prune sur fond corail) : on y lit la déclinaison Kids de la barre.

## Goals / Non-Goals

**Goals :** naviguer entre les trois destinations, barre fidèle à la maquette, point d'entrée
clair pour les écrans des deux pistes.

**Non-Goals :** contenu de la Kids Zone (US-16 et suivantes), contenu des Réglages (US-23),
historique (US-11, qui ajoutera sa route depuis l'Accueil), animations de transition.

## Decisions

### 1. Navigation Compose avec routes typées
`androidx.navigation:navigation-compose` (2.8.x) et des routes `@Serializable` (`HomeRoute`,
`KidsZoneRoute`, `SettingsRoute`) : la bibliothèque officielle, déjà sérialisation Kotlin dans le
projet. Une liste `TopLevelDestination` (route, icône, libellé) nourrit la barre : ajouter un
onglet = une entrée.
- *Alternative* : un simple `when (onglet)` dans un `remember`. Rejetée : pas de pile de retour,
  pas de sauvegarde d'état, et l'historique (US-11) aura besoin de vraies routes.

### 2. Navigation entre onglets « à la Material »
`navigate(route) { popUpTo(startDestination) { saveState = true }; launchSingleTop = true;
restoreState = true }` : un seul exemplaire par onglet, Retour ramène à l'Accueil, et le
`ChatViewModel` (lié à l'entrée de l'Accueil) survit aux allers-retours.

### 3. Barre : `Scaffold` + forme à encoche dessinée
`AppScaffold` (dans `ui/navigation/`) porte la barre ; les écrans ne la dessinent plus.
L'encoche est une `Shape` qui creuse un demi-cercle au-dessus de l'entrée active ; le rond actif
est décalé vers le haut. La position de l'encoche suit l'entrée active (pas d'animation dans ce
ticket).

### 4. Univers par destination
`AnimIATheme(universe)` est appliqué par destination dans le graphe, et la barre lit le même
univers : Kids Zone en `Universe.KIDS`, le reste en `CONSULTATION`.

### 5. Écrans d'attente dans `ui/navigation/placeholder/`
Un composable `ComingSoonScreen(titre)` partagé, supprimé quand l'US correspondante livre son écran.

## Risks / Trade-offs

- [Dépend de la PR #2 (charte)] → spec écrite maintenant, code après fusion de la PR #2.
- [Conflits avec la piste Kids qui ajoutera ses écrans] → chaque piste ne touche que sa route
  dans le graphe ; le graphe reste un fichier court.
- [Encoche dessinée à la main moins fidèle] → comparaison avec la capture Figma à l'émulateur.
