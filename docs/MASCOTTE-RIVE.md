# Brief Rive — la chenille animée (US-48)

Ce fichier est le contrat entre l'animation Rive et l'appli. Tant qu'il est respecté, il suffit de déposer
le fichier dans l'appli : aucun code à changer.

## Livrable
- Un fichier **`mascot.riv`**, à placer dans `app/src/main/res/raw/mascot.riv`.
- Poids visé : **< 500 Ko**. Artboard carré (par ex. 512 × 512), chenille centrée, **pieds en bas au centre**,
  fond transparent.

## Style
- La chenille actuelle (`res/drawable/mascot.xml`) : corps vert à anneaux, grosses lunettes noires, sourire.
- Rendu « volume » souhaité : dégradés doux, ombre portée légère, reflets sur les lunettes, sans texture.
- Lisible de 48 à 200 dp : formes simples, contours nets.
- Variante « livre » (elle lit un livre) pour les réponses et le Fun Fact : le livre apparaît dans l'humeur PARLE.

## Machine à états (noms exacts, sensibles à la casse)
- Machine à états : **`Chenille`**
- Entrée nombre : **`humeur`** (0 à 7)
- Déclencheur : **`toucher`** (l'utilisateur touche la chenille : petit saut ou rire, puis retour à l'humeur)

| `humeur` | Nom | Où dans l'appli | Animation attendue (en boucle sauf mention) |
|---|---|---|---|
| 0 | REPOS | accueil, avatar | respire, cligne des yeux, remonte ses lunettes de temps en temps |
| 1 | SALUE | tutoriel | salut de la tête ou d'une patte |
| 2 | ECOUTE | micro, écoute d'un cri | tête penchée, regard attentif |
| 3 | REFLECHIT | réponse en préparation, chargement des jeux | regarde en l'air, petite loupe ou bulle « … » |
| 4 | PARLE | réponse de la chenille, Fun Fact | bouche qui bouge, lit son livre |
| 5 | CONTENTE | fin de partie moyenne, bonne réponse | sourire, petit saut |
| 6 | DESOLEE | erreur, pas de réseau, rien reconnu | tête basse, haussement d'épaules |
| 7 | FETE | partie réussie (Kids) | danse, confettis |

- Transitions douces entre humeurs (0,2 à 0,4 s), pas de coupure nette.
- La machine doit pouvoir **se reposer** (état stable) : Rive arrête alors de calculer, ce qui économise la batterie.

## Construction recommandée (voir `docs/AUDIT-ANIMATION-MASCOTTE.md`)
- **Calques parallèles** dans la machine `Chenille` : corps (piloté par `humeur`), tête/regard (variantes
  mélangées pour ne jamais répéter le repos à l'identique), yeux (clignement indépendant, parfois double),
  bouche (formes de bouche pendant PARLE), réactions (`toucher`).
- **Squelette** : chaîne de 6 à 8 os le long du corps + maillage pour faire onduler les anneaux en vague
  (de la queue vers la tête, décalage par anneau) ; os à part pour les lunettes ; contrainte IK pour le regard.
- **Principes** : anticipation avant chaque saut, écrasement à volume constant, la tête et les lunettes
  arrivent après le corps, ralentis partout, transitions de 0,2 à 0,4 s.
- Clé sur toutes les propriétés animées dans chaque timeline.
- Référence de timing et de jeu d'acteur : l'animation actuelle de l'appli (US-49) donne déjà les poses et
  les durées de chaque humeur ; le fichier Rive doit faire au moins aussi bien, avec l'ondulation en plus.

## Accessibilité
- Si le téléphone a « Supprimer les animations », l'appli n'utilise pas Rive et affiche la chenille fixe.
- Pas de clignotement rapide (moins de 3 flashs par seconde).

## Tester le fichier
1. Déposer `mascot.riv` dans `app/src/main/res/raw/`.
2. Lancer l'appli : la chenille de l'accueil doit être au REPOS, passer à REFLECHIT pendant une question,
   à PARLE à côté de la réponse ; dans les jeux, FETE en fin de partie.
