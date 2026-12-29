## Décisions

1. **Règle dans le domaine** (`ShortAnswer.clip`), fonction pure : testable sur la JVM, indépendante
   du modèle Groq utilisé.
2. **45 mots** (et non 40) : petite marge pour ne pas couper une réponse qui respecte presque la
   consigne ; l'italique Markdown (`*Vulpes vulpes*`) compte comme un mot normal.
3. **Découpage des phrases** : fin de phrase = `.`, `!` ou `?` suivi d'un espace. Les abréviations
   rares (« env. ») peuvent couper une phrase trop tôt : sans gravité, la réponse reste lisible.
4. **Coupure de secours** au dernier `;` ou `,` avant la limite ; sans ponctuation, coupure au 45e mot.
