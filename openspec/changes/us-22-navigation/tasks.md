## 0. Préalable

- [ ] 0.1 PR #2 (charte US-24) fusionnée dans `develop`, puis rebaser cette branche dessus

## 1. Navigation

- [ ] 1.1 Ajouter `navigation-compose` au catalogue de versions et à l'app ; vérifier que `assembleDebug` passe
- [ ] 1.2 Créer les routes typées et `TopLevelDestination` (Accueil, Kids Zone, Réglages)
- [ ] 1.3 Créer le graphe (`AnimIANavHost`) avec l'univers par destination ; `MainActivity` l'affiche

## 2. Barre du bas

- [ ] 2.1 Refaire `AnimIABottomBar` selon « Navbar States » (rond actif dans l'encoche, icônes, descriptions TalkBack, toucher ≥ 48 dp) avec aperçus des 3 états ; vérifier contre la capture Figma
- [ ] 2.2 `AppScaffold` porte la barre ; retirer la barre de `ChatScreen`

## 3. Écrans d'attente

- [ ] 3.1 `ComingSoonScreen` (mascotte + texte) pour Kids Zone et Réglages

## 4. Vérification

- [ ] 4.1 Test instrumenté ou manuel dans l'émulateur : chaque scénario de la spec (onglets, Retour, onglet retouché, conversation conservée)
- [ ] 4.2 `openspec validate us-22-navigation --strict` ; PR vers `develop`
