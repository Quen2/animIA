## ADDED Requirements

### Requirement: Messages d'erreur compréhensibles
Une erreur SHALL être affichée avec un message en français simple, jamais le texte technique de
l'exception :
- pas de réseau (hôte introuvable, délai dépassé, connexion coupée) → « Pas de connexion internet.
  Vérifie ta connexion et réessaie. » ;
- HTTP 401 ou 403 → « Le service d'IA est indisponible pour le moment. » ;
- HTTP 429 → « Trop de demandes d'un coup. Réessaie dans quelques secondes. » ;
- HTTP 5xx → « Le service ne répond pas. Réessaie dans un instant. » ;
- autre → le message de repli propre à l'action (ex. « L'IA n'a pas pu répondre. »).

#### Scenario: Clé Groq invalide
- **WHEN** l'appel à l'IA répond HTTP 401
- **THEN** le message « Le service d'IA est indisponible pour le moment. » s'affiche

#### Scenario: Mode avion
- **WHEN** l'utilisateur pose une question sans réseau
- **THEN** le message « Pas de connexion internet. Vérifie ta connexion et réessaie. » s'affiche

### Requirement: Réessayer
Pour une erreur de réseau ou de service (pas pour « aucun animal reconnu »), le message SHALL
proposer « Réessayer », qui relance la dernière action échouée sans la ressaisir.

#### Scenario: Réessayer après une coupure
- **WHEN** la réponse de l'IA a échoué faute de réseau, le réseau revient, et l'utilisateur touche
  « Réessayer »
- **THEN** la même question est renvoyée et la réponse s'affiche, sans doublon de la question

### Requirement: Aucun article
Quand la recherche est terminée sans aucun article, le fil SHALL afficher « Aucun article
scientifique trouvé pour cet animal. » à la place de la liste.

#### Scenario: Animal sans article
- **WHEN** la réponse est affichée et la recherche PubMed n'a rien trouvé
- **THEN** le message « Aucun article scientifique trouvé pour cet animal. » s'affiche sous la réponse
