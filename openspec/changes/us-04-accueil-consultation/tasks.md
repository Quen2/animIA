## 1. Ressources
- [ ] 1.1 Exporter le fond forêt (`286:2096`) de Figma, le convertir en WebP ≤ 300 Ko dans `res/drawable-nodpi/bg_forest.webp`.

## 2. Accueil
- [ ] 2.1 `AskBar` : texte-bouton, icône photo, chevron + menu (Galerie, Voix, Cri d'animal), libellés TalkBack, cibles ≥ 48 dp.
- [ ] 2.2 Réécrire `ConsultationHome` : fond, titre ombré + trait, `AskBar`, chenille, indicateur d'état.
- [ ] 2.3 `ChatScreen` : états Accueil / Chat (`rememberSaveable`), `BackHandler`, factoriser les actions photo / galerie / voix / cri.
- [ ] 2.4 `ChatInputBar` : focus et clavier à l'ouverture du mode chat.

## 3. Barre de navigation flottante
- [ ] 3.1 `AnimIABottomBar` : panneau 309 dp centré, arrondi, ombre, marge basse.
- [ ] 3.2 `AnimIAApp` : contenu sous la barre ; marges basses du chat.

## 4. Vérification
- [ ] 4.1 `assembleDebug` et `testDebugUnitTest` passent.
- [ ] 4.2 Dans le navigateur (Playwright) : chaque scénario de la spec, capture côte à côte avec la maquette.
- [ ] 4.3 Scénarios US-22 toujours vrais (onglets, Retour, conversation gardée).
