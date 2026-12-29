## ADDED Requirements

### Requirement: Réponse courte bornée
Une réponse courte de l'assistant SHALL contenir au plus 45 mots une fois affichée. Une réponse plus
longue SHALL être raccourcie en gardant les phrases entières qui tiennent dans la limite.

#### Scenario: Réponse déjà courte
- **WHEN** l'assistant répond en 30 mots
- **THEN** la réponse est affichée telle quelle

#### Scenario: Plusieurs phrases trop longues
- **WHEN** l'assistant répond en trois phrases qui font 60 mots au total
- **THEN** seules les premières phrases qui tiennent en 45 mots sont affichées

#### Scenario: Une seule phrase trop longue
- **WHEN** l'assistant répond par une seule phrase de 51 mots
- **THEN** la phrase est coupée au dernier « ; » ou « , » avant la limite, et se termine par « … »

### Requirement: Présentation de l'animal
Pour une question générale (« Parle-moi du renard roux »), la consigne SHALL demander une présentation
de l'animal (apparence, habitat, alimentation) plutôt qu'un résumé des articles scientifiques.

#### Scenario: Question ouverte
- **WHEN** l'utilisateur écrit « Parle-moi du renard roux »
- **THEN** la réponse décrit l'animal lui-même, pas le sujet d'un article (ex. un virus)

### Requirement: Réponses longues non touchées
La réponse détaillée (« Voir plus de détails »), les résumés d'articles et les Fun Facts SHALL ne pas
être raccourcis par cette règle.

#### Scenario: Réponse détaillée
- **WHEN** l'utilisateur demande plus de détails et l'assistant répond en 200 mots
- **THEN** les 200 mots sont affichés
