## Décisions

1. **Illustration** : le groupe Figma « Group » (chenille + livre, 122 × 81) exporté en SVG puis
   converti en `VectorDrawable` (40 tracés, aplats et opacités, sans dégradé).
2. **`AnswerCard`** : `Row` — colonne gauche (illustration 104 dp + lien), bulle à droite
   (`weight(1f)`). Bulle dédiée plutôt que `DialogBubble` : texte long aligné à gauche et pointe
   à gauche, alors que `DialogBubble` centre un texte court avec la pointe en bas.
3. **Focus** : `ChatInputBar` reçoit `focusSignal: Int` ; chaque incrément redemande le focus
   (`LaunchedEffect(focusSignal)`), ce qui ouvre le clavier.
4. Hors ticket : le fond forêt derrière les articles et le carrousel de la maquette (US-11).
