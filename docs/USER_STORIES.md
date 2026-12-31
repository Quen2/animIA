# AnimIA — Backlog / User Stories

> Tickets prêts pour Trello — **1 section `###` = 1 carte**.
> Basé sur la maquette Figma [animaux](https://www.figma.com/design/VNAFEWgDIJTvBinlYWmxB1/animaux?node-id=145-2).
>
> **Légende état**
> ⚙️ = déjà (partiellement) présent dans le code · 🆕 = à développer · 🎨 = design/UI
>
> **Légende priorité** : 🔴 Haute · 🟠 Moyenne · 🟢 Basse
>
> Estimations = temps de dev indicatif (front + logique), hors imprévus.

---

## 🏷️ EPIC 1 — Onboarding / Introduction (mascotte « Chenille »)

### US-01 · Écran de démarrage (splash + mascotte)
**En tant qu'**utilisateur qui ouvre l'app, **je veux** un écran de démarrage avec le logo AnimIA et la mascotte, **afin de** comprendre tout de suite où je suis.
**Écran Figma** : `Intro - 4` (mascotte chenille à lunettes + bulle « Dialog »).
**Critères d'acceptation**
- [ ] Logo « AnimIA » affiché en haut, fond forêt vert.
- [ ] Mascotte visible avec une bulle de dialogue.
- [ ] Transition automatique (ou au tap) vers l'écran suivant.
**État / notes** : 🆕 UI · 🎨 · fond dégradé vert déjà dans `ui/theme/Color.kt`.
**Estimation** : 2 h · **Priorité** : 🟠

### US-02 · Tutoriel d'introduction en plusieurs étapes
**En tant que** nouvel utilisateur, **je veux** un mini-tutoriel guidé par la mascotte, **afin de** savoir comment poser une question, prendre une photo et utiliser la voix.
**Écrans Figma** : `Intro - 4`, `Intro - 5`, `Intro - 6` (bulles `Dialog component`).
**Critères d'acceptation**
- [ ] Au moins 3 étapes défilables (swipe ou bouton « Suivant »).
- [ ] Chaque étape = 1 bulle de dialogue de la mascotte.
- [ ] Indicateur de progression (points).
- [ ] Bouton « Passer » disponible à tout moment.
**État / notes** : 🆕
**Estimation** : 4 h · **Priorité** : 🟠

### US-03 · Ne plus revoir l'onboarding
**En tant qu'**utilisateur récurrent, **je veux** que l'onboarding ne s'affiche qu'à la première ouverture, **afin de** ne pas le revoir à chaque lancement.
**Critères d'acceptation**
- [ ] Flag « onboarding vu » persisté (DataStore / SharedPreferences).
- [ ] Aux lancements suivants → on arrive direct sur l'accueil.
- [ ] Option pour rejouer le tuto depuis les Réglages (voir US-24).
**État / notes** : 🆕
**Estimation** : 2 h · **Priorité** : 🟢

---

## 🏷️ EPIC 2 — Consultation IA (« Shazam des animaux »)

### US-04 · Écran d'accueil de consultation
**En tant qu'**utilisateur, **je veux** un écran d'accueil avec une barre « Poser une question » et la mascotte, **afin de** lancer une identification facilement.
**Écran Figma** : `Deuxième consultation` (titre AnimIA, champ « Poser une question » avec icône appareil photo, mascotte, navbar, chevron).
**Critères d'acceptation**
- [ ] Barre de recherche « Poser une question » avec icône caméra à gauche et chevron à droite.
- [ ] Mascotte affichée au centre.
- [ ] Barre de navigation en bas (accueil / consultation / réglages — voir US-23).
- [ ] Tap sur la barre → ouvre le chat (US-05).
**État / notes** : ⚙️ `ui/chat/ChatScreen.kt` existe déjà.
**Estimation** : 3 h · **Priorité** : 🔴

### US-05 · Poser une question par texte (chat)
**En tant qu'**utilisateur, **je veux** écrire une question sur un animal et recevoir une réponse de l'IA, **afin d'**apprendre sans prendre de photo.
**Écrans Figma** : `ChatBox`, `ChatBox - with keyboard`, `ChatBox - with keyboard and new msg`.
**Critères d'acceptation**
- [ ] Champ de saisie « Write your message » + bouton envoyer.
- [ ] Message utilisateur en bulle à droite (vert), réponse IA en bulle à gauche.
- [ ] Horodatage sous chaque message.
- [ ] Historique du fil scrollable.
- [ ] Appel à Groq (Llama 3.3) via le repository.
**État / notes** : ⚙️ `ChatViewModel.kt` + `data/groq/` déjà présents.
**Estimation** : 4 h · **Priorité** : 🔴

### US-06 · Identifier un animal par photo
**En tant qu'**utilisateur, **je veux** prendre une photo (ou en choisir une), **afin que** l'app identifie l'animal et me donne des infos.
**Écran Figma** : icône appareil photo dans la barre (`add_a_photo`) + `Clip, Attachment`.
**Critères d'acceptation**
- [ ] Bouton caméra ouvre l'appareil photo / la galerie.
- [ ] Image classée en local par les modèles TFLite (oiseaux/insectes/plantes/générique).
- [ ] Nom scientifique extrait → déclenche recherche d'articles (US-11).
- [ ] Aperçu de la photo prise dans le fil de discussion.
- [ ] Message clair si aucun animal détecté avec confiance suffisante.
**État / notes** : ⚙️ `ml/AnimalClassifier.kt` + `ml/ImageLoader.kt` présents.
**Estimation** : 5 h · **Priorité** : 🔴

### US-07 · Poser une question à la voix
**En tant qu'**utilisateur, **je veux** dicter ma question au micro, **afin d'**interroger l'app sans taper.
**Écran Figma** : icône `microphone` dans la barre de saisie.
**Critères d'acceptation**
- [ ] Bouton micro lance la reconnaissance vocale (fr-FR).
- [ ] Le texte reconnu remplit le champ de saisie.
- [ ] Gestion de la permission micro (demande + refus).
- [ ] Retour visuel pendant l'écoute.
**État / notes** : ⚙️ `audio/SpeechRecognizerHelper.kt` présent.
**Estimation** : 3 h · **Priorité** : 🟠

### US-08 · Identifier un animal par son cri
**En tant qu'**utilisateur, **je veux** enregistrer le cri d'un animal, **afin de** l'identifier à l'oreille (chien, chat, oiseau, grenouille…).
**Critères d'acceptation**
- [ ] Enregistrement micro ~4 s.
- [ ] Classification via YAMNet (`yamnet.tflite`).
- [ ] Résultat affiché dans le fil + déclenche articles/infos si pertinent.
- [ ] Gestion permission micro et échec de reconnaissance.
**État / notes** : ⚙️ `audio/AnimalSoundClassifier.kt` + `yamnet.tflite` présents.
**Estimation** : 4 h · **Priorité** : 🟠

### US-09 · Afficher la réponse de l'IA (mascotte + bulle)
**En tant qu'**utilisateur, **je veux** une réponse claire présentée par la mascotte, **afin de** lire l'explication de façon ludique.
**Écran Figma** : `Articles` (mascotte + livre + bulle « Réponse », « Une autre question ? »).
**Critères d'acceptation**
- [ ] Réponse affichée dans une bulle « Réponse » avec la mascotte.
- [ ] En dessous : les articles associés (US-11).
- [ ] Bouton / lien « Une autre question ? » pour relancer.
**État / notes** : ⚙️ composants `ui/chat/components/` (Mascot, MessageBubble).
**Estimation** : 3 h · **Priorité** : 🟠

### US-10 · Indicateur de chargement & gestion des erreurs
**En tant qu'**utilisateur, **je veux** un retour visuel pendant l'analyse et des messages d'erreur clairs, **afin de** ne pas être bloqué sans comprendre.
**Critères d'acceptation**
- [ ] Indicateur « analyse en cours… » pendant classification / appel Groq.
- [ ] Erreur réseau → message + possibilité de réessayer.
- [ ] **Clé Groq invalide (HTTP 401)** → message explicite (« service IA indisponible »).
- [ ] Aucun article trouvé → message neutre, pas d'écran vide.
**État / notes** : ⚙️ `ui/chat/components/StatusIndicator.kt`. ⚠️ le 401 = clé Groq morte (piège connu).
**Estimation** : 3 h · **Priorité** : 🔴

---

## 🏷️ EPIC 3 — Articles scientifiques (PubMed)

### US-11 · Afficher les articles liés à l'animal
**En tant qu'**utilisateur curieux, **je veux** voir des articles scientifiques sur l'animal identifié, **afin d'**approfondir.
**Écran Figma** : `Articles` (liste de cartes : image + titre + extrait).
**Critères d'acceptation**
- [ ] Liste scrollable de cartes article (image, titre, extrait).
- [ ] Données issues de PubMed (esearch → esummary → efetch).
- [ ] État de chargement + état « aucun article ».
**État / notes** : ⚙️ `data/pubmed/` + `ui/chat/components/ArticleCard.kt`.
**Estimation** : 4 h · **Priorité** : 🟠

### US-12 · Ouvrir le détail d'un article
**En tant qu'**utilisateur, **je veux** ouvrir un article, **afin de** lire le résumé complet ou la source.
**Critères d'acceptation**
- [ ] Tap sur une carte → détail (résumé) ou ouverture du lien PubMed dans le navigateur.
- [ ] Gestion du cas « lien indisponible ».
**État / notes** : 🆕 (à confirmer selon l'existant).
**Estimation** : 2 h · **Priorité** : 🟢

---

## 🏷️ EPIC 4 — Historique

### US-13 · Consulter l'historique des consultations
**En tant qu'**utilisateur, **je veux** retrouver mes consultations passées, classées par type, **afin de** y revenir plus tard.
**Écran Figma** : `Historique` (sections « Photo » et « Recherche », grille de cartes).
**Critères d'acceptation**
- [ ] Deux sections : **Photo** (identifications image/son) et **Recherche** (questions texte).
- [ ] Cartes avec vignette + titre + extrait.
- [ ] Persistance locale des consultations (Room / DataStore).
- [ ] État vide géré (« aucune consultation »).
**État / notes** : 🆕 (pas de couche persistance visible côté code).
**Estimation** : 6 h · **Priorité** : 🟠

### US-14 · Rouvrir une consultation passée
**En tant qu'**utilisateur, **je veux** rouvrir une entrée d'historique, **afin de** revoir la réponse et les articles sans refaire l'analyse.
**Critères d'acceptation**
- [ ] Tap sur une carte → réouvre la conversation/résultat complet.
**État / notes** : 🆕 (dépend de US-13).
**Estimation** : 3 h · **Priorité** : 🟢

### US-15 · Supprimer une entrée / vider l'historique
**En tant qu'**utilisateur, **je veux** supprimer des entrées, **afin de** garder mon historique propre.
**Critères d'acceptation**
- [ ] Suppression d'une carte (swipe ou menu).
- [ ] Action « tout effacer » avec confirmation.
**État / notes** : 🆕
**Estimation** : 2 h · **Priorité** : 🟢

---

## 🏷️ EPIC 5 — Kids Zone (jeu / zoo enfant)

### US-16 · Accéder à la Kids Zone
**En tant qu'**enfant (ou parent), **je veux** accéder à un espace de jeu dédié, **afin de** découvrir les animaux de façon ludique.
**Écran Figma** : `Kids zone` (bouton globe central de la navbar).
**Critères d'acceptation**
- [ ] Entrée depuis le bouton central (globe) de la barre de navigation.
- [ ] Univers visuel distinct (couleurs vives, pas le thème vert de la consultation).
**État / notes** : 🆕 (aucun fichier « kids » côté code aujourd'hui).
**Estimation** : 3 h · **Priorité** : 🔴

### US-17 · Écran d'accueil Kids Zone (décor animé + JOUER)
**En tant qu'**enfant, **je veux** un écran coloré avec des animaux et un gros bouton JOUER, **afin de** lancer le jeu facilement.
**Écrans Figma** : `Kids zone` variantes neige (`263:2597`) et savane (`263:2623`) — titre « KIDS ZONE », zone d'aperçu, bouton **JOUER**, décor (renard/panda roux + neige, girafe/autruche + végétation).
**Critères d'acceptation**
- [ ] Titre « KIDS ZONE ».
- [ ] Zone d'aperçu du jeu + bouton **JOUER** bien visible.
- [ ] Éléments de décor illustrés (animaux, plantes, flocons).
- [ ] Animations légères (flocons, animaux) — optionnel mais souhaité.
**État / notes** : 🆕 · 🎨 assets présents dans Figma (`Kidszone - assets`, `Kidszone 2/3 - assets`).
**Estimation** : 8 h · **Priorité** : 🔴

### US-18 · Lancer le mini-jeu
**En tant qu'**enfant, **je veux** appuyer sur JOUER et démarrer un mini-jeu, **afin de** m'amuser en apprenant sur les animaux.
**Écran Figma** : `Preview game` + bouton `Boutton` (JOUER).
**Critères d'acceptation**
- [ ] Bouton JOUER → démarre le mini-jeu.
- [ ] Règle du jeu définie (⚠️ **à préciser** : quiz « reconnais l'animal » ? memory ? trouver l'animal dans le décor ?).
- [ ] Écran de fin / score simple.
**État / notes** : 🆕 · ❓ **concept de jeu à cadrer avant dev** (voir question en bas).
**Estimation** : à cadrer (12–20 h selon le concept) · **Priorité** : 🔴

### US-19 · Fun Fact (anecdote animalière)
**En tant qu'**enfant, **je veux** lire une anecdote rigolote sur un animal, **afin d'**apprendre quelque chose à chaque visite.
**Écran Figma** : bulle **FUN FACT** dans la Kids Zone.
**Critères d'acceptation**
- [ ] Bulle « Fun Fact » affichant une anecdote.
- [ ] Nouvelle anecdote à chaque ouverture / au tap.
- [ ] Contenu adapté aux enfants (source locale ou IA).
**État / notes** : 🆕
**Estimation** : 4 h · **Priorité** : 🟠

### US-20 · Changer d'environnement (forêt / neige / savane)
**En tant qu'**enfant, **je veux** explorer plusieurs décors avec des animaux différents, **afin de** varier les découvertes.
**Écrans Figma** : décors neige (panda roux, renard) et savane (girafe, autruche) — assets `Kidszone`, `Kidszone 2`, `Kidszone 3`.
**Critères d'acceptation**
- [ ] Au moins 2–3 environnements sélectionnables.
- [ ] Chaque décor a ses animaux propres.
- [ ] Navigation simple entre décors (flèches / swipe).
**État / notes** : 🆕 · 🎨
**Estimation** : 6 h · **Priorité** : 🟠

### US-21 · Interagir avec un animal (tap → nom + son)
**En tant qu'**enfant, **je veux** toucher un animal du décor et entendre son nom / son cri, **afin d'**apprendre en jouant.
**Critères d'acceptation**
- [ ] Tap sur un animal → affiche son nom + joue une petite animation/son.
- [ ] Feedback visuel au toucher.
**État / notes** : 🆕 (fonctionnalité inférée du décor interactif — à valider).
**Estimation** : 5 h · **Priorité** : 🟢

---

## 🏷️ EPIC 6 — Navigation & transverse

### US-22 · Barre de navigation principale
**En tant qu'**utilisateur, **je veux** une barre de navigation persistante, **afin de** passer entre accueil, Kids Zone et réglages.
**Écran Figma** : `Navbar States` (accueil / globe central / réglages).
**Critères d'acceptation**
- [ ] 3 entrées : accueil (consultation), bouton central (Kids Zone / globe), réglages.
- [ ] État actif mis en évidence.
- [ ] Présente sur les écrans concernés.
**État / notes** : 🆕 · 🎨 `Navbar States` défini dans Figma.
**Estimation** : 4 h · **Priorité** : 🔴

### US-23 · Écran Réglages
**En tant qu'**utilisateur, **je veux** un écran de réglages, **afin de** gérer les permissions, revoir le tuto et lire les infos de l'app.
**Critères d'acceptation**
- [ ] Accès aux permissions (caméra, micro).
- [ ] Bouton « revoir l'onboarding » (US-03).
- [ ] Section « à propos » (version, crédits, sources PubMed).
**État / notes** : 🆕
**Estimation** : 3 h · **Priorité** : 🟢

### US-24 · Design system / charte graphique
**En tant que** développeur, **je veux** centraliser couleurs, typographies et composants, **afin de** garder une UI cohérente entre les deux univers.
**Écrans Figma** : `Charte graphique`, `Icones`, `Dialog component`, `article card`, `histo card`, `Button V2`.
**Critères d'acceptation**
- [ ] Thème Material 3 (palette verte consultation + palette vive Kids Zone).
- [ ] Composants réutilisables : bulle, carte article, carte historique, bouton.
- [ ] Icônes et mascotte intégrées comme ressources.
**État / notes** : ⚙️ `ui/theme/` (Color, Theme) déjà là · à compléter pour la Kids Zone.
**Estimation** : 5 h · **Priorité** : 🟠

### US-32 · Passe de finition visuelle (toute l'appli)
**En tant qu'**utilisateur, **je veux** une appli soignée et agréable à regarder, **afin d'**avoir envie de l'utiliser et de la montrer.
**Écrans Figma** : tous (comparaison écran par écran avec la maquette).
**Critères d'acceptation**
- [ ] Chaque écran est comparé à sa maquette Figma (capture côte à côte) ; les écarts d'espacement, de tailles, d'arrondis et d'ombres sont corrigés.
- [ ] Une seule échelle d'espacements et de tailles de texte, appliquée partout (plus de valeurs au hasard).
- [ ] Transitions et animations légères : changement d'onglet, arrivée des bulles, chargement.
- [ ] Textes de l'IA propres : pas d'astérisques Markdown visibles, réponses courtes, nom de l'animal en français.
- [ ] Images allégées (miniatures Wikipédia au lieu de l'original) et cadrage soigné.
- [ ] Barre d'état lisible dans la Kids Zone (icônes claires sur fond prune).
- [ ] Contraste et tailles de toucher conformes (texte ≥ 4,5:1, cibles ≥ 48 dp).
**État / notes** : 🆕 🎨 · à faire à la fin, quand tous les écrans existent. Les écarts relevés en route (cf. PR des US) sont listés ici au fil de l'eau.
**Estimation** : 8 h · **Priorité** : 🟠

### US-48 · Mascotte animée (Rive)
**En tant qu'**utilisateur, **je veux** une chenille vivante qui réagit à ce qui se passe, **afin que** l'appli soit chaleureuse et que je comprenne son état d'un coup d'œil.
**Écrans Figma** : `Mascotte`, `Dialog component` (la chenille actuelle reste la référence de style).
**Critères d'acceptation**
- [ ] Un seul composant `AnimatedMascot(humeur)` utilisé partout où la chenille apparaît.
- [ ] 8 humeurs : repos, salue, écoute, réfléchit, parle, contente, désolée, fête, choisies selon l'état de l'appli.
- [ ] Fichier Rive `res/raw/mascot.riv` joué s'il est présent (machine à états « Chenille », entrée nombre « humeur », déclencheur « toucher ») ; sinon la chenille actuelle animée en Compose.
- [ ] Chenille fixe si « Supprimer les animations » est actif ; décrite pour TalkBack.
- [ ] Brief Rive pour la designeuse : `docs/MASCOTTE-RIVE.md`.
**État / notes** : 🆕 · audit et choix de Rive : `docs/AUDIT-MASCOTTE.md`. Le fichier `.riv` est à produire par la designeuse ou un·e freelance.
**Estimation** : 4 h (code) + animation Rive à part · **Priorité** : 🟠

---

## ❓ Points à cadrer avant dev
1. **Concept du mini-jeu (US-18)** : quiz d'identification ? cherche-et-trouve dans le décor ? memory ? → l'estimation en dépend fortement.
2. **Historique (EPIC 4)** : quelle persistance (Room vs DataStore) et quelles données garder ?
3. ~~**Contenu Fun Fact / Kids**~~ → **décidé** : générés par l'IA, avec garde-fous enfants (voir `PLAN.md`).
4. ~~**Détail article (US-12)**~~ → **décidé** : écran dans l'appli, résumé par l'IA + lien PubMed.
