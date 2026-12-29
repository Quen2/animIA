## Why

L'écran d'accueil actuel (fond crème, mascotte, texte, barre de saisie collée en bas avec cinq
boutons) ne ressemble pas à la maquette, et Ylian le trouve « vraiment moche ». C'est le premier
écran que l'on voit : la maquette Figma « Deuxième consultation » en donne une version bien plus
simple et plus belle. US-04 est le premier ticket de la piste A.

## What Changes

- Nouvel écran d'accueil, affiché tant qu'aucune question n'a été posée, fidèle à « Deuxième
  consultation » :
  - fond photo de forêt brumeuse (exporté de Figma) sur tout l'écran ;
  - titre « AnimIA » blanc, ombré, souligné d'un trait blanc ;
  - au centre, une barre « Poser une question » avec l'icône appareil photo à gauche et un
    chevron à droite ;
  - la chenille sous la barre.
- Toucher la barre ouvre le chat avec le clavier (le chat garde son look actuel ; il sera refait
  dans US-05).
- L'icône appareil photo lance la prise de photo ; le chevron ouvre un petit menu avec les autres
  façons de demander : Galerie, Voix, Cri d'animal.
- La barre de navigation devient flottante, comme dans la maquette : un panneau blanc arrondi,
  moins large que l'écran, posé au-dessus du fond. Elle garde le comportement de US-22.
- Retour Android depuis le chat vide → revient à l'accueil.

## Capabilities

### New Capabilities
- `consultation-accueil`: écran d'accueil de la consultation et passage vers le chat.

### Modified Capabilities
Aucune spécifiée (la barre de navigation change d'apparence, pas de comportement : les scénarios
de `us-22-navigation` restent valables).

## Impact

- `ui/consultation/components/ConsultationHome.kt` : réécrit.
- Nouveaux : `ui/consultation/components/AskBar.kt` (barre « Poser une question » + menu),
  `res/drawable-nodpi/bg_forest.webp`.
- `ui/consultation/ChatScreen.kt` : état « accueil / chat », barre de saisie seulement en mode chat.
- `ui/consultation/components/ChatInputBar.kt` : demande le focus à l'ouverture.
- `ui/navigation/AnimIABottomBar.kt`, `AnimIAApp.kt` : barre flottante, contenu sous la barre.
