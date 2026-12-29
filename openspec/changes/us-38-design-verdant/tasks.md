- [x] 1.1 Tokens et police Inter Tight ; test de contraste.
- [x] 1.2 Briques Verdant (surfaceCard, GlassChip, TwoToneText, rayons).
- [x] 1.3 Écrans : accueil, réponse, articles, détail d'article, historique, réglages, barre.
- [x] 1.4 Build + tests ; émulateur : captures de chaque écran.

## Notes de réalisation

- Gris neutre assombri à `#212620` (au lieu de `#232822`) : l'indication de saisie passait à 4,46:1, sous le seuil de 4,5:1.
- Clavier ouvert sur l'accueil : la chenille passe à 72 dp et la pastille disparaît, sinon la roue des réglages passait sous la barre d'état.
- Trouvé en vérifiant les articles : les titres restaient en anglais. gpt-oss passait ses 1 500 jetons à réfléchir (1 498) et n'écrivait rien. Le modèle texte reçoit maintenant `reasoning_effort: low` (30 titres traduits en 807 jetons). Test de non-régression dans `GroqAssistantGatewayTest`.
- Le résumé d'article passe par `lightMarkdown` : plus d'astérisques visibles (`*Science*`).
- Kids Zone hors de ce ticket : elle suit la maquette Figma (US-39).
