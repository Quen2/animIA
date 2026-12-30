# Audit UX d'AnimIA — 29/12/2026

Audit fait du point de vue d'un utilisateur, sur `develop` (après US-40), installation neuve dans l'émulateur
(Pixel 6, Android 15, texte à 100 %), puis vérification à 160 % de texte. Chaque parcours a été joué en entier.

Parcours joués : premier lancement et tutoriel · photo depuis la galerie · photo avec l'appareil photo ·
cri d'animal · dictée vocale · question écrite · « Plus de détails » · liste et détail d'articles ·
historique (rouvrir, supprimer, tout effacer) · réglages · Kids Zone (Fun Fact, 3 jeux) · mode avion.

Limites : la reconnaissance des cris et le modèle photo hors ligne ne tournent pas sur l'émulateur (x86_64) ;
le micro de l'émulateur n'entend rien. Ces points restent à vérifier sur téléphone.

Priorités : **P1** = l'utilisateur est bloqué ou trompé · **P2** = gêne ou confusion · **P3** = finition.

---

## P1 — Bloquant ou trompeur

| # | Écran | Constat | Correction proposée |
|---|---|---|---|
| 1 | Conversation | **La dictée ne s'arrête jamais** quand rien n'est entendu : « Écoute en cours… » reste affiché (14 s et plus), sans texte entendu ni délai. La pilule est sous les boutons, loin du micro. (`p8.jpg`) | Délai de 8 s puis « Je n'ai rien entendu, réessaie ». Afficher le texte entendu en direct dans le champ. Indicateur d'écoute collé au micro. |
| 2 | Accueil | **La tuile « Cri » est mise en avant alors que la fonction peut être indisponible** : l'app demande le micro, puis répond « La reconnaissance des cris n'est pas disponible sur cet appareil ». (`p3.jpg`, `p4.jpg`) | Tester la disponibilité au démarrage. Si indisponible : tuile grisée « Cri — indisponible sur ce téléphone », sans demander le micro. |
| 3 | Conversation | **Deux voix différentes** : les réponses viennent de « La chenille répond » (nouvelle carte), les messages d'échec de « AnimIA » (ancienne bulle avec avatar). On croit parler à deux personnes. (`p3.jpg`, `p4.jpg`) | Un seul style : tout message de l'app passe par la carte de la chenille. |
| 4 | Détail d'article | **Le résumé affiche une phrase d'échec de l'IA** : « Je n'ai pas d'informations suffisantes pour résumer l'article. » (`p5.jpg`) | Si PubMed n'a pas de résumé, ne pas appeler l'IA ; afficher « Cet article n'a pas de résumé public » et le bouton « Lire l'article complet ». Filtrer aussi la réponse de l'IA si elle refuse. |
| 5 | Partout | **Photos de l'animal en collage** : pour « chat », l'en-tête, l'historique et le détail montrent une mosaïque de 12 chats (`Exemple_de_races_de_chats…jpg`). Illisible en vignette. (`p5.jpg`, `p6.jpg`) | Écarter aussi les noms de fichier « races », « exemple », « breeds », « variet » ; sinon prendre la photo de Wikipédia anglais. |

## P2 — Gêne ou confusion

| # | Écran | Constat | Correction proposée |
|---|---|---|---|
| 6 | Démarrage | Flash **blanc** avec l'icône générique, puis tutoriel **sombre** : rupture brutale. (`p1.jpg`) | Écran de démarrage sombre (`#141611`) avec la chenille. |
| 7 | Tutoriel | Grand vide entre le titre et les bulles ; bulles en petit texte qui **s'empilent** (3 bulles à l'étape 3) ; le titre seul n'explique rien. (`p1.jpg`) | Une phrase claire sous chaque titre, une seule bulle par étape, texte 16 sp, chenille plus grande. |
| 8 | Accueil | Le champ « ou écris ta question » n'a **pas de bouton envoyer** : il faut deviner la touche Entrée. | Flèche d'envoi qui apparaît dès qu'il y a du texte. |
| 9 | Accueil | Titre « Quel animal veux-tu découvrir ? » collé au bord droit ; pastille « Shazam des animaux » minuscule. (`p1.jpg`) | Marges de 24 dp, titre sur deux lignes, pastille plus lisible ou retirée. |
| 10 | Conversation | Bouton « nouvelle conversation » = icône de **rechargement** sans texte, en haut à droite : on ne sait pas qu'il efface la conversation. | Pilule « Nouvelle question » avec texte. |
| 11 | Conversation | Après une photo, l'app **écrit à la place de l'utilisateur** : « J'ai pris en photo : Renard roux (Vulpes vulpes). Peux-tu m'en parler ? ». (`p2.jpg`) | Sous la photo : carte « Identifié : Renard roux · *Vulpes vulpes* ». |
| 12 | Conversation | Pendant le chargement : avatar d'en-tête = **rond noir vide** ; « L'IA réfléchit… » en pilule blanche hors charte. (`p2.jpg`) | Chenille qui lit + « La chenille cherche… » dans le style de la carte réponse. |
| 13 | Conversation | Après une photo non reconnue, l'en-tête affiche toujours l'animal précédent (« Renard roux »). (`p3.jpg`) | L'en-tête suit le dernier animal reconnu ; sinon il ne change pas mais le message le dit (« Je reste sur le renard roux »). |
| 14 | Barre du bas | Onglets inactifs = icônes seules ; le **globe** ne fait pas penser à « Kids Zone ». | Icône enfant/ballon pour Kids Zone ; libellé court sous les icônes inactives. |
| 15 | Historique | Suppression **sans annulation** (poubelle posée sur la photo, facile à toucher par erreur). Boîte « Effacer tout l'historique ? » en violet clair, hors charte. (`p6.jpg`) | Bandeau « Supprimé — Annuler » ; boîte de dialogue aux couleurs de l'app. |
| 16 | Kids Zone | Fun Fact en petit texte serré ; anecdotes parfois **douteuses** (« le renard roux crie Aha ! »). (`p8.jpg`) | Texte 16 sp ; consigne de l'IA : seulement des faits vérifiables, pas d'onomatopées inventées ; repli sur une liste de faits écrits à la main. |
| 17 | Memory | 12 cartes « ? » sans consigne. (`p9.jpg`) | Phrase « Retourne deux cartes pour trouver les paires ». |
| 18 | Cherche et trouve | Les nuages passent **devant** les animaux du haut. (`p9.jpg`) | Nuages derrière les animaux. |

## P3 — Finition

| # | Écran | Constat | Correction proposée |
|---|---|---|---|
| 19 | Articles | Sous-titre « 30 articles scientifiques… » très pâle ; noms de revues en anglais tronqués. (`p5.jpg`) | Contraste du sous-titre ; année en premier, revue après. |
| 20 | Réglages | « À propos » long et technique pour un utilisateur. (`p7.jpg`) | Deux lignes + « Sources et licences » repliable. |
| 21 | Icône | Icône d'app générique (silhouette blanche sur rond vert). | Icône chenille. |
| 22 | Conversation | Heure sous chaque message : bruit visuel. | Heure seulement quand elle change de minute ou au premier message. |

## Ce qui marche bien

- Identification photo (galerie et appareil photo) rapide et juste ; la photo s'affiche dans le fil.
- Réponse courte lisible, « Plus de détails » utile, titres d'articles traduits.
- Mode avion : message clair et « Réessayer » dans le fil ; les jeux affichent « Il faut internet ».
- Historique : rouvrir une consultation remet tout le fil.
- Kids Zone : changement de thème par jeu, trois jeux jouables, aucun défilement.
- Texte à 160 % : plus aucun mot coupé (US-40).

## Découpage proposé

- **US-41 — Fiabilité (P1, #1 à #5)** : dictée, cri, une seule voix, résumé d'article, photos.
- **US-42 — Clarté accueil et conversation (P2, #6 à #15)**.
- **US-43 — Kids Zone et finition (P2 #16 à #18, P3 #19 à #22)**.
