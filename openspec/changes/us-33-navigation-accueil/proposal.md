## Why

Retours d'Ylian après essai sur téléphone (2026-12-29) :
- on ne peut pas glisser d'un écran à l'autre ;
- l'Accueil doit être au milieu de la barre de navigation, l'Historique à gauche, et les Réglages
  derrière une roue dentée en haut à gauche ;
- le titre « AnimIA » est à retirer et la barre de question doit passer sous la mascotte ;
- écrire une question fait quitter l'accueil pour un chat vide : on doit rester sur l'accueil ;
- le menu caché derrière le chevron n'est pas clair ;
- le design est à revoir d'urgence, en s'inspirant de la page Dribbble « Agroverde » (fond vert très
  sombre, grandes photos de nature, titres blancs, boutons pilule blancs, barre de navigation en
  pilule translucide).

## What Changes

- **Navigation** : trois pages qu'on fait défiler du doigt — Historique, Accueil (au milieu, page de
  départ), Kids Zone. La barre du bas suit le glissement. Retour ramène à l'Accueil, puis quitte.
- **Réglages** : roue dentée en haut à gauche de l'Accueil ; s'ouvrent par-dessus, Retour les ferme.
- **Accueil** : plus de titre ; mascotte au centre, champ de question juste dessous, dans lequel on
  écrit directement (le clavier s'ouvre sur place). Sous le champ, quatre boutons visibles avec leur
  nom : Photo, Galerie, Voix, Cri. Le menu du chevron disparaît.
- **Après l'envoi** : la conversation s'affiche sur la même page, sur le même fond, avec le champ de
  question en bas.
- **Style Agroverde (partie consultation)** : fond vert très sombre, photo de forêt assombrie en
  fond, texte blanc et gris clair, boutons pilule blancs, barre de navigation en pilule sombre
  translucide avec l'onglet actif en pilule blanche. La Kids Zone garde ses couleurs.

## Capabilities

### New Capabilities
- `home-navigation`: pages glissables, accueil centré, saisie sur place, style sombre.

### Modified Capabilities
Aucune (remplace la barre à encoche de US-22 et l'accueil de US-04).

## Impact

Modifiés : `AnimIAApp` (pager à la place du NavHost), `TopLevelDestination`, `AnimIABottomBar`,
`ChatScreen`, `ConsultationHome`, `ChatInputBar`, `AnimIAColors` (palette sombre Consultation),
`HistoryScreen` (devient une page). Supprimés : `AskBar` (menu du chevron), `NotchedBarShape`.
