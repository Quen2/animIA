## ADDED Requirements

### Requirement: Réponse sur un écran
Après une question, l'écran SHALL afficher sans défiler l'en-tête de l'animal, la bulle de réponse de
la mascotte et les boutons « Plus de détails » et « Articles (N) ». La réponse détaillée SHALL faire
au plus 110 mots.

#### Scenario: Réponse courte
- **WHEN** l'utilisateur demande « Parle-moi du renard roux »
- **THEN** l'en-tête, la réponse et les deux boutons sont visibles sans défiler

#### Scenario: Plus de détails
- **WHEN** l'utilisateur touche « Plus de détails »
- **THEN** la réponse développée fait au plus 110 mots

### Requirement: Articles sur une page à part
Les articles SHALL être accessibles par le bouton « Articles (N) », qui ouvre une page dédiée ; Retour
SHALL ramener à la réponse.

#### Scenario: Ouvrir les articles
- **WHEN** l'utilisateur touche « Articles (30) »
- **THEN** une page liste les 30 articles ; Retour ramène à la réponse

### Requirement: Titres en français simple
Les titres des articles SHALL être affichés traduits en français courant et simplifiés (15 mots au
maximum). En cas d'échec de la traduction, le titre original SHALL s'afficher. Le détail d'un article
SHALL montrer aussi le titre original.

#### Scenario: Traduction réussie
- **WHEN** la liste des articles est chargée
- **THEN** chaque carte affiche un titre en français de 15 mots au plus

#### Scenario: Traduction impossible
- **WHEN** l'IA ne répond pas ou renvoie moins de lignes que de titres
- **THEN** les titres sans traduction s'affichent en version originale

### Requirement: Résumé d'article court
Le résumé d'un article par l'IA SHALL faire au plus 60 mots.

#### Scenario: Résumé
- **WHEN** l'utilisateur ouvre un article
- **THEN** le résumé affiché fait au plus 60 mots
