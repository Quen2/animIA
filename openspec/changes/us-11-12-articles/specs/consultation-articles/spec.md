## ADDED Requirements

### Requirement: Ouvrir un article dans l'appli
Toucher une carte article SHALL ouvrir l'écran « Article » de l'appli (et non le navigateur), avec
la photo de l'animal, le titre original, les auteurs, la revue et l'année.

#### Scenario: Ouvrir un article sur le renard
- **WHEN** l'utilisateur touche la première carte article après une question sur le renard
- **THEN** l'écran « Article » s'affiche avec le titre de cet article et ses références

### Requirement: Résumé en français par l'IA
L'écran SHALL afficher « Résumé en français », rédigé par l'IA à partir du résumé PubMed en 3 à 5
phrases simples, sans inventer d'information. Pendant la rédaction : « La chenille lit
l'article… ». Sans résumé PubMed : « Cet article n'a pas de résumé disponible. », sans appel à l'IA.
Un résumé déjà rédigé SHALL être réaffiché sans nouvel appel pendant la consultation. En cas
d'échec, le message d'erreur de US-10 s'affiche avec « Réessayer ».

#### Scenario: Article avec résumé
- **WHEN** l'article a un résumé PubMed
- **THEN** l'indicateur s'affiche puis le résumé en français remplace l'indicateur

#### Scenario: Article sans résumé
- **WHEN** l'article n'a pas de résumé PubMed
- **THEN** le texte « Cet article n'a pas de résumé disponible. » s'affiche et l'IA n'est pas appelée

### Requirement: Lien vers l'article complet
Le bouton « Lire l'article complet » SHALL ouvrir le lien de l'article ; si le lien est vide ou
qu'aucune appli ne peut l'ouvrir, le message « Le lien de cet article n'est pas disponible. »
s'affiche.

#### Scenario: Lien absent
- **WHEN** l'article n'a pas de lien et l'utilisateur touche « Lire l'article complet »
- **THEN** le message « Le lien de cet article n'est pas disponible. » s'affiche

### Requirement: Retour au fil
Le geste Retour ou la flèche « Retour » SHALL ramener au fil de la consultation, à la même position.

#### Scenario: Revenir
- **WHEN** l'utilisateur fait Retour depuis l'écran « Article »
- **THEN** le fil réapparaît avec la carte de l'article visible
