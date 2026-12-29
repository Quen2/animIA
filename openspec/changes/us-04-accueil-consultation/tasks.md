## 1. Ressources
- [x] 1.1 Exporter le fond forêt (`286:2096`) de Figma, le convertir en WebP ≤ 300 Ko dans `res/drawable-nodpi/bg_forest.webp`.

## 2. Accueil
- [x] 2.1 `AskBar` : texte-bouton, icône photo, chevron + menu (Galerie, Voix, Cri d'animal), libellés TalkBack, cibles ≥ 48 dp.
- [x] 2.2 Réécrire `ConsultationHome` : fond, titre ombré + trait, `AskBar`, chenille, indicateur d'état.
- [x] 2.3 `ChatScreen` : états Accueil / Chat (`rememberSaveable`), `BackHandler`, factoriser les actions photo / galerie / voix / cri.
- [x] 2.4 `ChatInputBar` : focus et clavier à l'ouverture du mode chat.

## 3. Barre de navigation flottante
- [x] 3.1 `AnimIABottomBar` : panneau 309 dp centré, arrondi, ombre, marge basse.
- [x] 3.2 `AnimIAApp` : contenu sous la barre ; marges basses du chat.

## 4. Vérification
- [x] 4.1 `assembleDebug` et `testDebugUnitTest` passent.
- [x] 4.2 Dans le navigateur (Playwright) : chaque scénario de la spec, capture côte à côte avec la maquette.
- [x] 4.3 Scénarios US-22 toujours vrais (onglets, Retour, conversation gardée).

## Notes de réalisation (2026-12-28)
- Fond : la photo d'origine de Figma (3008 × 2000) recadrée comme dans la maquette, avec le même
  voile vert recalculé (écart moyen < 1 niveau de couleur avec la maquette). WebP de 8 Ko.
- Texte « Poser une question » en gris foncé (`textMuted`) au lieu du gris très clair de la maquette
  (#D1D1D1, contraste 1,3:1 illisible) : l'accessibilité passe avant la fidélité.
- Clavier ouvert : la barre de navigation se cache pour que la saisie reste collée au clavier.
- Retour depuis le chat vide : le premier Retour ferme le clavier (comportement Android), le second
  revient à l'accueil.
- Vérifié dans le navigateur (Playwright) : ouverture, toucher la barre → chat + clavier, Retour →
  accueil, chevron → menu, Galerie → « Renard roux », Kids Zone puis Accueil → chat conservé.
  TalkBack : « Prendre une photo », « Poser une question », « Autres façons de demander » ; cibles
  48 × 48 dp, zone de texte 243 × 64 dp. 12 tests unitaires OK.
- Prise de photo non testée sur l'émulateur (pas de caméra virtuelle active) : même action qu'avant.
- À trancher avec la designeuse : sur cet écran, la maquette met le globe (Kids Zone) dans le rond
  central alors que l'Accueil est actif. On garde la règle d'US-22 (le rond suit l'onglet actif).
