## Décisions

1. **Banque dans le domaine** (`KidsAnimals.ALL`) : liste Kotlin, pas de fichier à lire ; les jeux
   suivants (memory, cherche-et-trouve) la réutilisent. Le milieu prépare US-20 (décors).
2. **Règle du jeu pure** : `QuizGame` (immuable) — `start(bank, random)`, `answer(name)`,
   `next()`, `isOver`, `score` — testée sur la JVM avec un `Random` à graine fixe.
3. **Photos** : port existant `EncyclopediaRepository.findImage(latin, français)` ; le ViewModel
   cherche les 5 photos en parallèle avant d'afficher la question 1 ; un animal sans photo est
   remplacé par un autre de la banque (au plus 10 essais). Aucune photo et une erreur réseau →
   écran « Il faut internet… ».
4. **Écran par-dessus l'accueil Kids Zone** (état local `playing`), même logique que l'article
   (US-12) : pas de route, la barre de navigation reste visible.
5. Menu des jeux (US-18) : avec un seul jeu, JOUER lance directement le quiz ; le menu viendra avec
   le deuxième jeu (memory, US-18b).
