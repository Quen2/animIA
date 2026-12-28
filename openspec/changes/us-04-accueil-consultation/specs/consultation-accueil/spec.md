## ADDED Requirements

### Requirement: Écran d'accueil fidèle à la maquette
Tant qu'aucune question n'a été posée, l'onglet Accueil SHALL afficher l'écran « Deuxième
consultation » : fond forêt sur tout l'écran (barre d'état comprise), titre « AnimIA » blanc et
souligné en haut, barre « Poser une question » au centre, chenille dessous, barre de navigation
flottante en bas. La barre de saisie du chat MUST NOT être affichée sur cet écran.

#### Scenario: Ouverture de l'appli
- **WHEN** l'utilisateur ouvre l'appli sans conversation en cours
- **THEN** il voit le fond forêt, le titre, la barre « Poser une question », la chenille et la barre
  de navigation flottante, et aucun autre champ de saisie

### Requirement: Poser une question écrite depuis l'accueil
Toucher la zone de texte de la barre SHALL ouvrir le chat avec le champ de saisie actif et le
clavier ouvert.

#### Scenario: Toucher la barre
- **WHEN** l'utilisateur touche « Poser une question »
- **THEN** le chat s'affiche, le champ de saisie a le focus et le clavier est ouvert

#### Scenario: Revenir sans avoir rien envoyé
- **WHEN** le chat est ouvert sans aucun message et l'utilisateur fait Retour
- **THEN** l'accueil réapparaît

#### Scenario: Après la première question
- **WHEN** l'utilisateur a envoyé une question
- **THEN** le chat reste affiché (avec la réponse), y compris après un changement d'onglet

### Requirement: Autres façons de demander
L'icône appareil photo SHALL lancer la prise de photo (avec la demande de permission si besoin).
Le chevron SHALL ouvrir un menu avec « Galerie », « Voix » et « Cri d'animal », qui lancent les
mêmes actions que les boutons actuels du chat.

#### Scenario: Photo depuis l'accueil
- **WHEN** l'utilisateur touche l'icône appareil photo et prend une photo d'animal
- **THEN** l'identification démarre et le chat s'affiche avec le résultat

#### Scenario: Galerie depuis le menu
- **WHEN** l'utilisateur ouvre le menu du chevron et choisit « Galerie », puis une photo de renard
- **THEN** l'identification démarre et le chat affiche « Renard roux »

### Requirement: Barre de navigation flottante
La barre de navigation SHALL être un panneau blanc arrondi, centré, moins large que l'écran et posé
au-dessus du contenu (le fond reste visible autour), avec l'onglet actif dans le rond de l'encoche.
Son comportement (US-22) MUST rester identique.

#### Scenario: Fond visible autour de la barre
- **WHEN** l'accueil est affiché
- **THEN** le fond forêt est visible à gauche, à droite et sous la barre de navigation

### Requirement: Accessibilité de l'accueil
La barre « Poser une question », l'icône appareil photo et le chevron SHALL avoir chacun un libellé
lu par TalkBack et une zone de toucher d'au moins 48 dp.

#### Scenario: Lecture TalkBack
- **WHEN** TalkBack parcourt l'accueil
- **THEN** il annonce « Poser une question », « Prendre une photo » et « Autres façons de demander »
