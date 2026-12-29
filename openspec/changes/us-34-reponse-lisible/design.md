## Décisions

1. **Un seul appel pour tous les titres** : la liste numérotée part en un message ; la réponse est
   lue ligne par ligne (`1. …`). Une ligne manquante ou vide → titre original pour ce rang. Coût :
   ~1 appel par consultation, lancé en parallèle de la réponse, sans la retarder.
2. **Titres traduits dans l'état** (`articleTitles: Map<id, String>`) plutôt que dans
   `ScientificArticle` : le modèle garde la donnée source, l'interface choisit quoi afficher.
3. **Bornes de longueur** : la consigne fixe la longueur ; `ShortAnswer.clip` (US-32b) sert aussi de
   garde-fou pour les détails (110 mots) et les résumés (60 mots).
4. **Page des articles** : posée par-dessus l'Accueil comme le détail d'un article ; elle coupe le
   glissement entre pages (`onOverlayChange`).
