## ADDED Requirements

### Requirement: La dictée s'arrête d'elle-même
La dictée vocale SHALL s'arrêter après 8 secondes sans parole et l'app SHALL afficher « Je n'ai rien entendu » avec une consigne.

#### Scenario: Rien n'est dit
- **WHEN** l'utilisateur lance la dictée et ne parle pas pendant 8 secondes
- **THEN** l'écoute s'arrête, l'indicateur disparaît et le message « Je n'ai rien entendu. Touche le micro et parle près du téléphone. » s'affiche

#### Scenario: Le système ne reconnaît rien
- **WHEN** la reconnaissance renvoie un résultat vide, « aucune correspondance » ou « délai de parole dépassé »
- **THEN** le même message s'affiche

### Requirement: La tuile Cri reflète la disponibilité
L'app SHALL vérifier au démarrage si la reconnaissance des cris fonctionne sur l'appareil et SHALL griser la tuile « Cri » sinon.

#### Scenario: Reconnaissance indisponible
- **WHEN** le modèle de reconnaissance des cris ne peut pas se charger
- **THEN** la tuile « Cri » est grisée avec la mention « indisponible »
- **AND** la toucher affiche l'explication sans demander l'autorisation du micro

### Requirement: Une seule voix dans la conversation
Chaque message de l'app dans la conversation SHALL s'afficher comme un message de la chenille, dans le même style que la réponse.

#### Scenario: Photo non reconnue
- **WHEN** l'app répond « Je ne reconnais pas d'animal sur cette photo »
- **THEN** le message s'affiche avec la chenille et la bulle de réponse, pas avec une autre identité

### Requirement: Pas de refus de l'IA affiché comme résumé
Le détail d'article SHALL ne jamais montrer comme résumé une réponse où l'IA dit ne pas pouvoir résumer.

#### Scenario: L'IA refuse
- **WHEN** l'IA répond qu'elle n'a pas assez d'informations
- **THEN** la section affiche « Pas de résumé en français pour cet article : ouvre-le en entier. »

### Requirement: Pas de mosaïque comme photo d'animal
Le choix de la photo SHALL écarter les mosaïques de races et de variétés, et prendre alors la photo d'une autre édition de Wikipédia.

#### Scenario: Chat
- **WHEN** Wikipédia français propose « Exemple_de_races_de_chats….jpg »
- **THEN** cette image est écartée et la photo de Wikipédia anglais est utilisée
