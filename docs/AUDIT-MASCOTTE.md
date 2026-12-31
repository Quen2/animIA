# Audit — mascotte animée (31/12/2026)

Demande d'Ylian : « un modèle 3D de qualité, animé, vraiment pro et clean, pas fait à la va-vite ».

## 1. État actuel
- La chenille est **une image vectorielle fixe** (`mascot.xml`, 12 Ko) et une variante qui lit (`mascot_book.xml`).
- Elle apparaît à 9 endroits : accueil, réponse de la chenille, tutoriel, Fun Fact, chargements et fins de partie des 3 jeux, avatar.
- **Aucune animation, aucun état** : elle a la même tête quand elle réfléchit, se trompe ou félicite.
  C'est le plus gros manque : une mascotte « pro » réagit à ce qui se passe.

## 2. Ce que font les autres applis
- **Duolingo** (la référence des mascottes d'appli) : personnages animés avec **Rive**, choisi pour sa
  « State Machine », qui relie les animations (états) entre elles. Lèvres synchronisées avec l'audio,
  expressions, mouvements de caméra pilotés par la machine à états, sans séquences pré-calculées lourdes.
- Duolingo a **essayé un Duo en vraie 3D** à l'époque d'iOS 7 : l'équipe l'a jugé « creepy » (texture
  dérangeante) et est revenue à une géométrie très simple, pensée pour l'animation.
- Usage type : la mascotte sourit et salue après plusieurs bonnes réponses, pleure si l'on ne revient pas,
  accompagne l'accueil, les écrans vides et la progression.

## 3. Options techniques sur Android

| Option | Rendu | Interactivité | Poids / perf | Effort et risque |
|---|---|---|---|---|
| **A. Vraie 3D temps réel** (glTF + SceneView / Filament, natif Compose) | Volume, lumière, rotation possible | États par animations glTF | Moteur 3D en plus dans l'APK, GPU et batterie sollicités ; s'ajoute au flou du verre | Très élevé : modèle, rig sur mesure (une chenille n'est pas humanoïde), 8 à 10 animations |
| **B. Rive** (vectoriel animé avec squelette + machine à états) | 2D soigné, peut imiter le volume (ombrages, reflets) | Excellente : états, transitions, réactions au toucher, lèvres | Fichiers légers ; la machine s'arrête quand l'animation est au repos (économie d'énergie) | Moyen : un artiste Rive anime la chenille actuelle |
| **C. 3D pré-calculée** (rendue dans Blender, jouée en séquences WebP/vidéo) | Le plus « 3D pro » à l'écran | Changement d'état seulement, pas de réaction fine | Lourd (une séquence par état et par taille) | Élevé : modèle + rendus ; pas de retouche dans l'appli |
| **D. 3D générée par IA** (Meshy, Tripo + rig automatique) | Variable | Comme A | Comme A | Rapide mais **c'est le « fait à la va-vite »** refusé : les rigs auto marchent mal sur les créatures non humanoïdes, gros nettoyage à prévoir |

## 4. Recommandation
**Option B, Rive, avec un rendu « volume ».** C'est ce que fait l'appli de référence du secteur, après avoir
abandonné la 3D ; c'est la seule option qui donne une chenille **vivante et réactive** partout sans alourdir
l'appli ni la batterie (déjà sollicitées par les décors animés et le flou).

Si la vraie 3D reste un objectif (par exemple pour la Kids Zone uniquement) : option A, avec un modèle fait
par un artiste 3D, jamais généré à la va-vite.

**Point honnête** : je peux intégrer la mascotte, écrire la machine à états côté code et tout brancher ;
je ne peux pas produire moi-même un modèle ou un rig de niveau professionnel. L'illustration doit venir
de votre designeuse ou d'un·e freelance. Ordres de prix publics constatés : de 450 $ (modèle + rig de base)
à 2 000-10 000 $ pour une mascotte 3D complète animée.

## 5. États dont la chenille a besoin (brief pour l'artiste)

| État | Où dans l'appli | Animation |
|---|---|---|
| Repos | accueil, avatar | respire, cligne des yeux, remonte ses lunettes de temps en temps |
| Salue | tutoriel, premier lancement | coucou de la tête |
| Écoute | micro, cri d'animal | tête penchée, « oreilles » attentives |
| Réfléchit | chargement de la réponse, des jeux | regarde en l'air, petite loupe |
| Parle / lit | réponse, Fun Fact | bouche qui bouge, lit son livre |
| Contente | animal reconnu, bonne réponse | saut, sourire |
| Désolée | erreur, pas de réseau, rien reconnu | baisse la tête, haussement |
| Fête | fin de partie réussie (Kids) | danse, confettis |

Contraintes : fichier < 500 Ko, 60 images/s sur un téléphone moyen, version fixe si « Supprimer les
animations » est actif, lisible de 48 à 200 dp, mêmes couleurs et lunettes que la chenille actuelle.

## 6. Plan proposé (ticket US-48)
1. Valider l'option (B recommandée) et le brief ci-dessus avec la designeuse.
2. Côté code, dès maintenant : composant `AnimatedMascot(state)` branché sur les 9 endroits et les états
   de l'appli, avec la chenille actuelle en remplacement tant que le fichier animé n'existe pas.
3. Intégrer le fichier animé quand il est livré, vérifier poids, fluidité et accessibilité.

## Sources
- Duolingo, « World character visemes » : https://blog.duolingo.com/world-character-visemes
- Rive, appel vidéo de Lily (Duolingo) : https://rive.app/blog/duolingo-s-ai-powered-video-call-brings-lily-to-life
- Apple Developer, « The evolution of the Duolingo owl » : https://developer.apple.com/news/?id=e2e1faj4
- Rive Android, machines à états : https://rive.app/docs/runtimes/android/state-machines
- SceneView (3D Compose, Filament) : https://github.com/sceneview/sceneview
- Rig automatique IA, comparatif 2026 : https://www.strayspark.studio/blog/ai-auto-rigging-showdown-2026-tripo-meshy-cascadeur-mixamo
- Meshy, rig de personnages : https://www.meshy.ai/tutorials/character-auto-rigging-workflow
- Prix des mascottes 3D (guide 2026) : https://pixune.com/blog/how-much-does-a-character-design-cost/
