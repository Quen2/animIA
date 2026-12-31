## ADDED Requirements

### Requirement: Humeur de la mascotte selon l'état
La mascotte SHALL prendre l'humeur qui correspond à ce que fait l'appli.

#### Scenario: Réponse en préparation
- **WHEN** l'IA prépare une réponse
- **THEN** la chenille de l'accueil a l'humeur « réfléchit »

#### Scenario: Écoute
- **WHEN** le micro ou l'écoute d'un cri est actif
- **THEN** la chenille a l'humeur « écoute »

#### Scenario: Jeu impossible sans réseau
- **WHEN** un jeu ne peut pas charger ses photos faute d'internet
- **THEN** la chenille a l'humeur « désolée »

#### Scenario: Fin de partie
- **WHEN** l'enfant termine une partie avec au moins la moitié des points
- **THEN** la chenille fait la fête ; sinon elle est contente et encourage

### Requirement: Fichier Rive s'il est présent
L'appli SHALL jouer `res/raw/mascot.riv` avec la machine à états « Chenille » quand le fichier existe, en
transmettant l'humeur par l'entrée nombre « humeur » et le toucher par le déclencheur « toucher ».

#### Scenario: Fichier absent
- **WHEN** l'appli ne contient pas de fichier `mascot.riv`
- **THEN** la chenille actuelle est affichée et animée en Compose selon son humeur

### Requirement: Accessibilité de la mascotte
La mascotte SHALL rester fixe quand « Supprimer les animations » est actif, et être annoncée par TalkBack
avec son humeur.

#### Scenario: Animations supprimées
- **WHEN** le réglage « Supprimer les animations » est actif
- **THEN** la chenille est affichée sans mouvement
