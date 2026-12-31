# US-48 — Mascotte animée (Rive)

## Pourquoi
Audit du 31/12 (`docs/AUDIT-MASCOTTE.md`) : la chenille est une image fixe à 9 endroits, la même quand elle
réfléchit, se trompe ou félicite. Ylian veut une mascotte animée, pro et propre ; Rive est retenu (choix de
Duolingo, léger, machine à états).

## Ce qui change
- Composant unique `AnimatedMascot(mood, size, book)` qui remplace tous les usages de la chenille.
- 8 humeurs (`MascotMood`) : REPOS, SALUE, ECOUTE, REFLECHIT, PARLE, CONTENTE, DESOLEE, FETE, choisies
  selon l'état de l'appli (chargement, micro, erreur, fin de partie…).
- **Rive** : runtime `app.rive:rive-android` 9.13.0. Si `res/raw/mascot.riv` existe, il est joué avec la
  machine à états « Chenille » : entrée nombre « humeur » (0 à 7, ordre de `MascotMood`) et déclencheur
  « toucher ». Le contrat est décrit dans `docs/MASCOTTE-RIVE.md` (brief pour la designeuse).
- **En attendant le fichier** : la chenille actuelle est animée en Compose (respiration, salut, tête penchée,
  sautillement, tête basse…), pour que l'appli soit déjà vivante.
- Le moteur Rive ajoute environ 8 Mo par type de processeur : l'APK ne garde que `arm64-v8a` (tous les
  téléphones récents) et `x86_64` (émulateur), ce qui allège aussi les autres bibliothèques natives.

## Hors périmètre
- Le dessin et l'animation dans Rive (designeuse ou freelance).
