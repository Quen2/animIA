# Audit — animer la chenille comme un·e animateur·rice Rive (31/12/2026)

Demande d'Ylian : « améliore les animations, regarde des guides sur animer des mascottes, fais un audit
vraiment complet pour te former en tant qu'animateur Rive ».

## 1. Les règles du métier

### Les 12 principes de Disney appliqués à la chenille
Les 12 principes viennent de *The Illusion of Life* (Johnston et Thomas, Disney, 1981). Pour une mascotte
d'interface, IBM conseille de garder les déformations discrètes : une boucle vue 100 fois par jour doit
rester douce.

| Principe | Ce que ça veut dire | Pour la chenille |
|---|---|---|
| Écrasement / étirement | donne poids et souplesse ; **le volume reste constant** | respiration et sauts : quand elle s'écrase, elle s'élargit d'autant |
| Anticipation | un petit mouvement inverse annonce l'action | elle se tasse avant de sauter, se penche en arrière avant de saluer |
| Mise en scène | une seule idée lisible à la fois | une humeur = une silhouette reconnaissable de loin (tête basse = désolée) |
| Pose à pose / continu | poses clés, puis intervalles | humeurs définies par des poses clés, mélangées entre elles |
| **Continuité et chevauchement** | les parties ne s'arrêtent pas en même temps | la tête suit le corps avec un léger retard, les lunettes rebondissent après |
| Ralentis (ease in/out) | rien ne démarre ni ne s'arrête d'un coup | courbes douces partout, sauf l'impact au sol |
| Arcs | les mouvements naturels suivent des courbes | la tête bascule en arc, pas en ligne droite |
| **Action secondaire** | un petit geste qui enrichit l'action principale | clignements, reflets des lunettes, lunettes remontées |
| Timing | le nombre d'images donne le caractère | rapide et rebondi = joie, lent = tristesse ou réflexion |
| Exagération | pousser pour être lisible | la fête est plus ample que la simple joie |
| Volume (solid drawing) | le personnage garde sa forme | aucune partie ne se déforme au point de casser le dessin |
| Charme (appeal) | on a envie de la regarder | regard vivant, bouche qui parle vraiment |

### Ce que fait Duolingo (référence du secteur)
- Pas d'état figé : leur guide de personnages demande d'éviter les poses statiques et sans expression.
- Repos vivant : hochements de tête, clignements, sourcils, dans le même système que les expressions.
- Bouche à part : les formes de bouche sont un état séparé des poses du corps, propre à chaque personnage.
- Combinaisons au lieu de clips : pour Lily, 8 animations de tête × 8 animations de corps donnent plus de
  64 variantes de repos, ce qui évite la boucle répétitive.
- Une animation de victoire propre à chaque personnage.

### Comment bouge une vraie chenille
Elle avance par une vague de contractions qui part de l'arrière et remonte vers l'avant, et chaque anneau
a son propre timing. En animation, c'est un mouvement en chaîne : chaque anneau suit le précédent avec un
décalage (« follow the leader »), on anime d'abord le mouvement principal, puis on ajoute les décalages.

## 2. Construire la chenille dans Rive (méthode pro)

### Découpage et squelette
- **Calques séparés** : corps, anneaux, tête, yeux, paupières, bouche (plusieurs formes), lunettes, reflets.
- **Chaîne d'os le long du corps** (6 à 8 os, de la queue à la tête) et un **maillage (mesh)** sur le corps :
  c'est ce qui permet l'ondulation des anneaux en vague.
- **Os à part pour les accessoires** (lunettes), bien rattachés à la tête dans la hiérarchie.
- **Contrainte IK** sur la tête pour la faire regarder vers un point ; l'ordre des contraintes compte
  (à force égale, la dernière gagne ; à force réduite, Rive mélange).
- Ne lier et pondérer que les formes influencées par au moins deux os (performance).

### Machine à états en calques parallèles
| Calque | Rôle | Pilotage |
|---|---|---|
| Corps | respiration, sauts, poses d'humeur | entrée nombre `humeur` (blend entre poses) |
| Tête / regard | inclinaisons, hochements, regard | variantes mélangées pour éviter la répétition |
| Yeux | clignement indépendant en boucle, parfois double | aucun : tourne tout seul |
| Bouche | formes de bouche, lèvres pendant PARLE | `humeur` = PARLE (ou visèmes plus tard) |
| Réactions | toucher → petit saut, rire | déclencheur `toucher` (listener) |

- **Clé sur toutes les propriétés animées dans chaque timeline**, sinon le personnage ne revient pas à la
  bonne pose en changeant d'état.
- Transitions de 0,2 à 0,4 s entre humeurs, jamais de coupure.
- Prévoir un **état stable** : la machine au repos ne calcule plus rien (batterie).

### Durées de référence
| Action | Durée |
|---|---|
| Respiration (repos) | 3 à 4 s par cycle |
| Clignement | 0,15 s (fermeture rapide, ouverture un peu plus lente), toutes les 2,5 à 5 s |
| Syllabe (bouche) | 0,12 à 0,25 s, avec des pauses |
| Saut de joie | 0,8 à 1 s : anticipation 15 %, vol 45 %, atterrissage et rebond 40 % |
| Transition d'humeur | 0,3 s |

## 3. Diagnostic de l'animation actuelle (US-48)
| Défaut | Principe enfreint |
|---|---|
| Le dessin entier bouge d'un bloc : tête, yeux et lunettes figés sur le corps | continuité et chevauchement |
| Aucun clignement, aucun reflet : le regard est mort | action secondaire, charme |
| La bouche ne bouge pas quand la chenille « parle » | mise en scène |
| Boucles sinusoïdales régulières, sans élan : effet mécanique | anticipation, ralentis, timing |
| Le saut n'a ni préparation, ni atterrissage | anticipation, écrasement |
| La respiration étire sans élargir : le volume change | écrasement / étirement |
| Changement d'humeur instantané : la pose saute | ralentis, pose à pose |
| Fête et joie se répètent à l'identique | exagération, variété |

## 4. Ce qui change maintenant (US-49, en attendant le fichier Rive)
- Le dessin de la chenille est découpé en **calques nommés** (corps, tête, yeux, bouche, lunettes,
  reflets), sans changer son apparence (vérifié au pixel près).
- Un **squelette d'animation par calques**, calculé à chaque image, reprend l'architecture Rive ci-dessus :
  corps + tête en retard + lunettes qui rebondissent + yeux qui clignent + bouche + reflets.
- Respiration à volume constant, sauts avec anticipation / vol étiré / atterrissage écrasé / rebond,
  clignements irréguliers (parfois doubles), lunettes remontées de temps en temps, reflets qui brillent,
  bouche qui parle avec des pauses, transitions de 0,3 s entre humeurs.

### Limites assumées
- Le corps est d'un seul tenant : pas d'ondulation des anneaux sans maillage (à faire dans Rive).
- La variante « livre » n'est pas découpée : elle n'a que les mouvements du corps.

## 5. Grille de relecture d'une animation
- [ ] On reconnaît l'humeur en silhouette, sans le texte.
- [ ] Rien ne démarre ni ne s'arrête d'un coup (sauf un impact voulu).
- [ ] Au moins une partie arrive après les autres.
- [ ] Le volume reste constant quand ça s'écrase.
- [ ] Le repos ne se répète pas à l'identique en moins de 10 s.
- [ ] Fluide à 60 images/s sur un téléphone moyen ; fixe si « Supprimer les animations ».
- [ ] Moins de 3 flashs par seconde.

## Sources
- Wikipédia, les 12 principes : https://en.wikipedia.org/wiki/Twelve_basic_principles_of_animation
- IBM Design, principes classiques : https://www.ibm.com/design/language/animation/classic-principles
- IxDF, les 12 principes appliqués à l'UI : https://ixdf.org/literature/article/ui-animation-how-to-apply-disney-s-12-principles-of-animation-to-ui-design
- Duolingo, visèmes des personnages : https://blog.duolingo.com/world-character-visemes
- Duolingo, personnages : https://design.duolingo.com/illustration/characters
- Rive, Lily de Duolingo : https://rive.app/blog/duolingo-s-ai-powered-video-call-brings-lily-to-life
- Rive, animation de personnages : https://rive.app/use-cases/character-animation
- Rive, contrainte IK : https://rive.app/docs/editor/constraints/ik-constraint
- Rive, tutoriel avatar : https://rive.app/use-cases/avatar-creator-tutorial
- Rive, rig interactif (calques parallèles, clignement) : https://rive.app/marketplace/28370-53642-interactive-character-rig-bones-joysticks-and-data-binding/
- Animation Mentor, chevauchement : https://www.animationmentor.com/?p=87279
- Locomotion de la chenille Manduca : https://cob.silverchair.com/jeb/article-pdf/213/13/2303/1426140/2303.pdf
