## Why

US-32 demande de vérifier le contraste et la taille des zones de toucher. Mesuré le 2026-12-29 (WCAG
2.1) : le texte blanc sur le vert de la charte (#2F8F5B) n'atteint que 4,0:1 (bulles, boutons), et
le texte vert sur crème 3,65:1 (liens « Gérer », « Revoir le tutoriel », messages d'état). Le minimum
pour un texte normal est 4,5:1. Les couleurs Kids passent toutes.

## What Changes

- Nouveau rôle de couleur `primaryStrong` : vert un peu plus foncé (#297C4F, 5,1:1 avec le blanc,
  4,6:1 sur crème), même teinte que la charte. Utilisé pour le texte de taille normale en vert et
  pour les fonds derrière un texte blanc (bulles, boutons pleins). En Kids, il vaut `primary`.
- Le vert de la charte reste pour les grands titres, les barres, les bordures et les icônes (seuil
  3:1, atteint).
- Test JVM du contraste de chaque paire de couleurs utilisée.
- Audit des zones de toucher sur tous les écrans dans l'émulateur : tout élément touchable fait au
  moins 48 × 48 dp ; correction des éléments trop petits.

## Capabilities

### New Capabilities
- `accessibility`: contraste minimal et taille des zones de toucher.

### Modified Capabilities
Aucune.

## Impact

Modifiés : `AnimIAColors` (+ `primaryStrong`), bulles, boutons pleins et textes verts de petite taille
(chat, réponse, article, réglages, tutoriel, état). Nouveau : `ContrastTest`.
