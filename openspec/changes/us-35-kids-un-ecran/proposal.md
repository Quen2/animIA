## Why

Retours d'Ylian sur téléphone (2026-12-29), partie enfants :
- toutes les informations doivent tenir sur un écran : il y a trop de défilement ;
- c'est fade : il faut plus d'animations ;
- le choix forêt / neige / savane n'est pas ce qui était voulu : sur la maquette, il y a un carré ;
  il faut un carré du même type avec **une languette (onglet) par jeu**, et **choisir un jeu change
  le thème de la page**.

## What Changes

- **Accueil Kids Zone sur un écran, sans défilement** : titre, carré du jeu (onglets + aperçu), JOUER,
  Fun Fact. Le carré prend la place restante.
- **Onglets du carré** : Quiz, Memory, Cherche et trouve. Toucher un onglet (ou glisser sur le carré)
  sélectionne le jeu ; JOUER lance directement le jeu choisi (plus de menu intermédiaire).
- **Thème par jeu** : Quiz = forêt (vert), Memory = neige (bleu nuit), Cherche et trouve = savane
  (brun chaud). Le fond de la page, le carré, la barre de navigation et le jeu lui-même prennent le
  thème, avec une transition de couleur animée. L'aperçu montre le décor et les animaux du milieu.
- **Animations** : transition de couleur entre thèmes, aperçu qui glisse d'un jeu à l'autre, bouton
  JOUER qui « respire », titre qui se balance doucement, Fun Fact en fondu ; les particules et la
  respiration des animaux (US-17b) restent. Tout est coupé si « Supprimer les animations » est actif.
- **Jeux sur un écran** : la page commune des jeux ne défile plus ; Quiz, Memory et Cherche et trouve
  se dimensionnent pour tenir dans l'écran.

## Capabilities

### New Capabilities
- `kids-home`: accueil Kids Zone sur un écran, onglets par jeu, thème par jeu, animations.

### Modified Capabilities
Aucune (remplace le menu des jeux de US-18b et les flèches de décor de US-20).

## Impact

Modifiés : `KidsZoneTab`, `KidsZoneScreen`, `DecorScene`, `DecorViewModel`, `GamePage`, `QuizScreen`,
`MemoryScreen`, `SeekScreen`, `AnimIAColors` (3 palettes), `Theme` (`KidsGameTheme`), `AnimIAApp`
(barre au thème du jeu). Supprimé : `GamesMenu` (l'énumération `KidsGame` reste).
