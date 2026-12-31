# Plan de travail AnimIA

Source des tâches : liste ClickUp **AnimIA** (copie locale : [USER_STORIES.md](USER_STORIES.md)).
Maquette : Figma « animaux ». Architecture à respecter : [ARCHITECTURE.md](ARCHITECTURE.md).

## Où on en est

| Fait | Reste |
|------|-------|
| Consultation IA qui marche : texte, voix, photo (Groq vision + repli TFLite), cri (YAMNet), articles PubMed + Wikipédia, réponse courte/détaillée | Tout l'habillage Figma, l'onboarding, l'historique, les réglages, la **Kids Zone** entière, la navigation, les tests |
| Refacto en couches (branche `refacto/architecture`) | La fusionner dans `main` avant tout le reste |

## Règles d'équipe

**Branches (Git Flow)**
- `main` = version stable, testée sur téléphone. On n'y pousse jamais directement : elle ne reçoit
  que `develop`, quand un lot de fonctionnalités est terminé et testé.
- `develop` = branche d'intégration. Toutes les branches de travail partent de `develop` à jour et
  y reviennent par pull request.
- Une branche par US : `feature/US-05-chat-texte`, `fix/…`, `refacto/…`.
- Pull request vers `develop`, relue par l'autre avant fusion. Pas de PR de plus d'une US.

```
git switch develop && git pull
git switch -c feature/US-05-chat-texte
# … travail, commits …
git push -u origin feature/US-05-chat-texte   # puis PR vers develop
```

**Commits** : `feat(consultation): …`, `fix(kidszone): …`, `refacto: …`, `test: …`, `docs: …`.

**Fini veut dire** : ça compile, ça tourne sur le téléphone, ça ressemble à l'écran Figma cité dans
l'US, les critères d'acceptation ClickUp sont cochés, la tâche ClickUp passe en « done ».

**Éviter les conflits** : chacun travaille dans ses packages (voir découpage). Les fichiers partagés
(`di/AppContainer.kt`, `ui/theme/`, `ui/navigation/`) se modifient dans de petites PR fusionnées vite.

## Ordre de travail

### Étape 0 : vérifier la refacto (½ j, les deux ensemble)
La refacto est fusionnée dans `main` et `develop`, et elle compile.
1. Ouvrir `develop` dans Android Studio, *Build > Rebuild*, lancer sur un téléphone.
2. Tester : question écrite, photo, galerie, voix, cri, « Voir plus de détails », reset.
3. Corriger ce qui casse dans une branche `fix/…` tirée de `develop`.

### Étape 1 : les fondations (≈ 1 j, en parallèle)
Ces deux US bloquent tous les écrans suivants.

| US | Quoi | Qui | Packages |
|----|------|-----|----------|
| US-24 | Design system : couleurs, polices, formes, icônes, mascotte de la page Figma « Charte graphique » ; palette Kids Zone | Dev A | `ui/theme/`, `ui/components/` |
| US-22 | Navigation : `NavHost` (Consultation, Historique, Kids Zone, Réglages), barre du bas « Navbar States » | Dev B | `ui/navigation/`, `MainActivity` |
| US-31 | Infra de test : JUnit + coroutines-test, premier test de `IdentifyAnimalFromPhotoUseCase` | Dev B | `app/src/test/` |

### Étape 2 : deux pistes en parallèle

**Piste A — Consultation, historique, réglages (Dev A)**, packages `ui/consultation`, `ui/history`,
`ui/settings`, `data/local`.

| Ordre | US | Écran Figma | Estim. |
|-------|----|-------------|--------|
| 1 | US-04 Accueil consultation | Deuxième consultation | 3 h |
| 2 | US-05 Chat texte (bulles, heure) | ChatBox (+ clavier) | 4 h |
| 3 | US-10 Chargement + erreurs (401 Groq = « service IA indisponible ») | — | 3 h |
| 4 | US-06 Photo (aperçu dans le fil) | ChatBox, icône add_a_photo | 5 h |
| 5 | US-07 Voix · US-08 Cri | ChatBox, icône micro | 7 h |
| 6 | US-09 Réponse mascotte + « Une autre question ? » | Articles | 3 h |
| 7 | US-11 Liste d'articles · US-12 Détail | Articles, article card | 6 h |
| 8 | US-13 Historique (Room) · US-14 Rouvrir · US-15 Supprimer | Historique, histo card | 11 h |
| 9 | US-23 Réglages · US-03 Onboarding vu une fois (DataStore) | — | 5 h |
| | | **Total** | **≈ 47 h** |

Pour l'historique : nouveau port `ConsultationHistory` dans `domain/port`, adaptateur Room dans
`data/local`, cas d'usage `SaveConsultationUseCase` / `GetHistoryUseCase`.

**Piste B — Kids Zone et onboarding (Dev B)**, packages `ui/kidszone`, `ui/onboarding`,
`domain/kids`, `data/kids`.

| Ordre | US | Écran Figma | Estim. |
|-------|----|-------------|--------|
| 1 | US-16 Entrée Kids Zone (bouton globe) | Kids zone | 3 h |
| 2 | US-17 Accueil Kids Zone (décor + JOUER) | Kids zone neige / savane | 8 h |
| 3 | US-20 Changer de décor (forêt, neige, savane) | Kidszone 1-2-3 assets | 6 h |
| 4 | US-18-0 Banque d'animaux partagée (prérequis des jeux) | — | 3 h |
| 5 | US-18 Menu des jeux · US-18a Quiz | Preview game, Boutton | 6 h |
| 6 | US-19 Fun Fact | bulle FUN FACT | 4 h |
| 7 | US-18b Memory | — | 5 h |
| 8 | US-21 Toucher un animal (nom + son) | décors | 5 h |
| 9 | US-01 Splash · US-02 Tutoriel mascotte | Intro 4-5-6, Dialog component | 6 h |
| 10 | US-18c Cherche-et-trouve (si temps) | décors | 6 h |
| | | **Total** | **≈ 52 h** |

Pour la Kids Zone : la banque d'animaux est un modèle du domaine (`domain/kids/KidsAnimal`) servi
par un port `AnimalBank` ; chaque jeu est un cas d'usage (`QuizGame`, `MemoryGame`) testable sans
écran. Les trois jeux partagent une interface `MiniGame` (Strategy) pour que le menu les lance tous
de la même façon.

### Étape 3 : tests et finitions (≈ 1 j, ensemble)
US-25 à US-30 de ClickUp : tests unitaires des cas d'usage et des parseurs (`LabeledAnswer`,
`PubMedParser`), adaptateurs Groq/PubMed avec faux serveur, états d'erreur, UI Compose, persistance,
mini-jeux. Chacun écrit les tests de sa piste au fil de l'eau ; cette étape comble les trous.

### Étape 4 : finition visuelle (≈ 1 j, ensemble)
US-32 : une fois tous les écrans faits, on compare chaque écran à Figma et on polit l'ensemble
(espacements, animations, textes de l'IA, images, contraste). Les défauts visuels repérés pendant
les autres US sont notés dans la carte US-32 plutôt que corrigés au fil de l'eau, sauf s'ils
bloquent l'US en cours.

### Étape 5 : mascotte animée (US-48)
Audit (`docs/AUDIT-MASCOTTE.md`) : Rive retenu, comme Duolingo. Le code prépare un composant unique et ses
8 humeurs, avec la chenille actuelle animée en attendant le fichier `.riv` ; la designeuse anime la
chenille dans Rive à partir du brief `docs/MASCOTTE-RIVE.md`, puis on remplace le fichier.

## Planning indicatif

| Semaine | Dev A | Dev B |
|---------|-------|-------|
| 1 | Étape 0 · US-24 · US-04 · US-05 · US-10 | Étape 0 · US-22 · US-31 · US-16 · US-17 |
| 2 | US-06 · US-07 · US-08 · US-09 | US-20 · US-18-0 · US-18 · US-18a |
| 3 | US-11 · US-12 · US-13 | US-19 · US-18b · US-21 |
| 4 | US-14 · US-15 · US-23 · US-03 · tests · US-32 | US-01 · US-02 · US-18c · tests · US-32 |

Base : ≈ 12 h de dev par personne et par semaine. À recaler chaque semaine selon ClickUp.

## Décisions (2026-12-28)
1. **Fun Fact / textes Kids** : générés par l'IA (Groq), avec garde-fous enfants dans la spec
   d'US-19 : consigne adaptée à 6-10 ans, phrases courtes, aucun sujet violent ou effrayant, et
   une petite liste d'anecdotes écrites à la main en secours si l'IA ne répond pas.
2. **Détail d'article (US-12)** : écran dans l'appli, avec un résumé de l'article rédigé par l'IA
   en français simple, et un lien « Lire l'article complet » vers PubMed.
3. **Répartition des pistes** : toujours ouverte, à décider en binôme.
