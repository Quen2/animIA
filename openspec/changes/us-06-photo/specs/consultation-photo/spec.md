## ADDED Requirements

### Requirement: Aperçu de la photo dans le fil
Dès qu'une photo est choisie ou prise, elle SHALL apparaître dans le fil dans une bulle utilisateur
(image arrondie, largeur max 220 dp), suivie de l'indicateur « Identification en cours… ».

#### Scenario: Photo depuis la galerie
- **WHEN** l'utilisateur choisit la photo d'un renard
- **THEN** la photo s'affiche aussitôt dans le fil, avec « Identification en cours… » dessous

### Requirement: Légende après identification
Quand l'animal est reconnu, la bulle de la photo SHALL prendre la légende « J'ai pris en photo :
<nom> (<nom latin>). Peux-tu m'en parler ? », puis la recherche d'articles et la réponse de l'IA
suivent.

#### Scenario: Renard reconnu
- **WHEN** l'identification renvoie « Renard roux / Vulpes vulpes »
- **THEN** la bulle affiche la photo et « J'ai pris en photo : Renard roux (Vulpes vulpes). Peux-tu m'en
  parler ? », puis la réponse d'AnimIA arrive

### Requirement: Aucun animal reconnu
Si aucun animal n'est reconnu, AnimIA SHALL répondre dans le fil : « Je ne reconnais pas d'animal
sur cette photo. Essaie avec une photo plus nette, l'animal bien au centre. » La photo reste dans le
fil.

#### Scenario: Photo sans animal
- **WHEN** l'utilisateur envoie la photo d'un paysage vide
- **THEN** la photo reste dans le fil et AnimIA répond par le message ci-dessus
