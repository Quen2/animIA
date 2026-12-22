## Purpose

Décrire comment AnimIA identifie l'animal d'une consultation (question écrite, dictée ou photo) et
obtient ses informations auprès des services externes (IA, articles scientifiques, encyclopédie).

## ADDED Requirements

### Requirement: Réponse de l'IA à une question
Quand une clé IA est configurée, l'app SHALL obtenir une réponse de l'IA pour chaque question écrite
ou dictée, en utilisant uniquement des modèles proposés par le service au moment de l'appel.

#### Scenario: Question écrite
- **WHEN** l'utilisateur envoie « Parle-moi du renard roux »
- **THEN** une réponse en français s'affiche sous la question

#### Scenario: Modèles disponibles
- **WHEN** on compare les modèles appelés par l'app à la liste des modèles du service
- **THEN** chaque modèle appelé fait partie de la liste

### Requirement: Identification par photo en ligne
L'app SHALL envoyer la photo à un modèle d'IA qui accepte les images, et n'utiliser les modèles
locaux qu'en repli (pas de réseau, réponse peu sûre ou échec).

#### Scenario: Photo d'un animal avec réseau
- **WHEN** l'utilisateur envoie la photo d'un animal et que le réseau fonctionne
- **THEN** le nom de l'animal reconnu par l'IA s'affiche

### Requirement: Accès à l'encyclopédie
Chaque requête vers Wikipédia SHALL identifier l'app par son nom et sa version, sans aucune donnée
personnelle de l'utilisateur.

#### Scenario: Fiche de l'animal
- **WHEN** l'animal d'une consultation est connu (ex. renard roux)
- **THEN** la photo de l'animal issue de Wikipédia s'affiche en tête de la consultation

#### Scenario: Rien de personnel
- **WHEN** on inspecte une requête envoyée à Wikipédia
- **THEN** elle ne contient ni nom, ni e-mail, ni identifiant de l'utilisateur

### Requirement: Repli nom latin
Quand l'IA ne trouve pas l'animal d'une question, l'app SHALL reconnaître un nom latin
« Genre espèce » écrit dans la question, sauf s'il s'agit des deux premiers mots d'une question plus
longue.

#### Scenario: Nom latin dans la phrase
- **WHEN** l'IA est indisponible et que la question est « Que mange le Vulpes vulpes ? »
- **THEN** la recherche d'articles porte sur « Vulpes vulpes »

#### Scenario: Début de phrase
- **WHEN** l'IA est indisponible et que la question est « Parle moi du renard roux »
- **THEN** « Parle moi » n'est pas pris pour un nom latin

#### Scenario: Nom latin seul
- **WHEN** l'IA est indisponible et que la question est « Vulpes vulpes »
- **THEN** la recherche d'articles porte sur « Vulpes vulpes »
