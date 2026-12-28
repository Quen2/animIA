## ADDED Requirements

### Requirement: Tutoriel au premier lancement
Au premier lancement, l'appli SHALL afficher le tutoriel : fond forêt, titre « AnimIA », la
chenille, et la bulle de l'étape 1. Les trois bulles sont :
1. « Salut ! Moi c'est Chenille, ta guide dans AnimIA. »
2. « Pose-moi une question, prends un animal en photo ou fais-moi écouter son cri. »
3. « Je te réponds et je te montre ce qu'en disent les scientifiques. On y va ? » avec le bouton
   « Débuter l'expérience ».
« Suivant » SHALL ajouter la bulle de l'étape suivante au-dessus des précédentes. Des points
indiquent l'étape (TalkBack : « Étape 2 sur 3 »). « Passer » SHALL être visible à chaque étape. La
barre de navigation n'est pas affichée pendant le tutoriel.

#### Scenario: Premier lancement
- **WHEN** l'appli est ouverte pour la première fois
- **THEN** le tutoriel s'affiche avec la bulle « Salut ! Moi c'est Chenille… » et « Étape 1 sur 3 »

#### Scenario: Avancer
- **WHEN** l'utilisateur touche « Suivant » deux fois
- **THEN** les trois bulles sont affichées et le bouton « Débuter l'expérience » est proposé

### Requirement: Vu une seule fois
Toucher « Débuter l'expérience » ou « Passer » SHALL fermer le tutoriel, ouvrir l'accueil et
enregistrer que le tutoriel a été vu ; les lancements suivants SHALL arriver directement sur
l'accueil.

#### Scenario: Passer puis relancer
- **WHEN** l'utilisateur touche « Passer » puis ferme et rouvre l'appli
- **THEN** l'appli s'ouvre sur l'accueil, sans tutoriel

### Requirement: Revoir le tutoriel
L'écran « Réglages » SHALL proposer « Revoir le tutoriel », qui rouvre le tutoriel à l'étape 1.

#### Scenario: Revoir depuis les réglages
- **WHEN** l'utilisateur touche « Revoir le tutoriel »
- **THEN** le tutoriel s'affiche à l'étape 1 ; à la fin, l'appli revient sur l'accueil
