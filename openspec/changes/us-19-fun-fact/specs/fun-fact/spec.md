## ADDED Requirements

### Requirement: Anecdote à chaque visite
À chaque ouverture de la Kids Zone et à chaque toucher de la bulle « FUN FACT », la bulle SHALL
afficher une nouvelle anecdote sur un animal de la banque, précédée de « Le savais-tu ? ». Pendant
la recherche, la bulle affiche « La chenille cherche une anecdote… ». TalkBack SHALL annoncer
l'action « Nouvelle anecdote ».

#### Scenario: Toucher la bulle
- **WHEN** l'enfant touche la bulle « FUN FACT »
- **THEN** « La chenille cherche une anecdote… » s'affiche puis une nouvelle anecdote

### Requirement: Garde-fous pour les enfants
La consigne envoyée à l'IA SHALL demander un fait vrai et bien établi, en une ou deux phrases
courtes, en français simple, sans violence, mort, peur, ni danger à imiter. L'appli SHALL rejeter
une réponse vide, de plus de 220 caractères, ou contenant un mot interdit, et afficher à la place
une anecdote de secours écrite à la main.

#### Scenario: Réponse inadaptée
- **WHEN** l'IA répond un texte contenant « sang »
- **THEN** la bulle affiche une anecdote de secours

### Requirement: Sans réseau
Sans réseau ou si l'IA ne répond pas, la bulle SHALL afficher une anecdote de secours, sans message
d'erreur.

#### Scenario: Mode avion
- **WHEN** l'enfant ouvre la Kids Zone en mode avion
- **THEN** une anecdote de secours s'affiche
