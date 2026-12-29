## Décisions

1. **Nom français** : l'extracteur demande une ligne de plus, `FRENCH: <nom commun en français>` ;
   `AnimalNames.frenchName` (optionnel). `FindQuestionSubjectUseCase` affiche `frenchName`, puis le
   nom anglais, puis le latin ; `searchName` ne change pas (PubMed indexe en anglais).
2. **Miniatures** : l'API Wikipédia renvoie `thumbnail` (330 px). On réécrit sa largeur en 960 px
   (`/330px-` → `/960px-`) : les serveurs Wikimedia n'acceptent que des largeurs standard (330, 500, 960, 1280…), 640 renvoie 400 ; sans miniature, on
   garde l'originale. Fonction pure `sizedThumbnail` testée.
3. **Contraste** : `KidsButton` passe à `colors.text` (prune #610A3C) sur `colors.action`
   (corail #F3A18A) : ≈ 6:1.
4. **Fondu** : `enterTransition = fadeIn(200 ms)`, `exitTransition = fadeOut(200 ms)` sur le NavHost.
5. **Clavier** : `WindowInsets.isImeVisible` ajouté aux clés du défilement automatique.
