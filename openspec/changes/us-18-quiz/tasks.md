- [x] 1.1 Banque `KidsAnimals` (18 animaux).
- [x] 1.2 `QuizGame` + tests (5 questions distinctes, 3 choix dont la bonne, score, fin, rejouer).
- [x] 1.3 `QuizViewModel` (photos en parallèle, remplacement, erreur réseau, réessayer).
- [x] 1.4 `QuizScreen` (chargement, question, retour visuel, fin) ; JOUER → quiz, Retour → Kids Zone.
- [x] 1.5 Build + tests ; émulateur : partie complète, mauvaise réponse, rejouer, mode avion.

## Notes de réalisation (2026-12-28)
- Émulateur : JOUER → « Je prépare les questions… » → question 1 sur 5 (photo de girafe, 3 noms) ;
  mauvaise réponse → « Raté, c'était : girafe », girafe en vert, boutons bloqués ; partie finie →
  « 2 bonnes réponses sur 5 » + encouragement ; « Rejouer » → nouvelle partie ; mode avion →
  « Il faut internet… » ; réseau revenu + « Réessayer » → question 1. 37 tests OK (6 nouveaux).
- Les libellés de `KidsButton` sont en capitales (charte) : à savoir pour les tests automatisés.
