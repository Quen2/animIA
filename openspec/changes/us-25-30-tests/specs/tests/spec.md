## ADDED Requirements

### Requirement: Parseurs testés
Les tests unitaires SHALL couvrir `LabeledAnswer` (clé trouvée, absente, « N/A », casse, nombre)
et `PubMedParser` (titres nettoyés du HTML, 3 auteurs au plus, article sans titre ignoré, découpage
des abstracts).

#### Scenario: Réponse « N/A »
- **WHEN** l'IA répond « SCIENTIFIC: N/A »
- **THEN** `LabeledAnswer.text("SCIENTIFIC")` vaut null

### Requirement: Cas d'usage testés
Les tests unitaires SHALL couvrir `AskAssistantUseCase` (consigne système en premier, demande de
détails ajoutée à la fin) et `LoadAnimalKnowledgeUseCase` (articles trouvés, repli sur la fiche
encyclopédique, aucune source, panne d'une source).

#### Scenario: Aucun article scientifique
- **WHEN** PubMed ne renvoie rien et Wikipédia a une fiche
- **THEN** la fiche devient l'article affiché et son texte sert de contexte

### Requirement: Adaptateurs réseau testés
Les adaptateurs Groq, PubMed et Wikipédia SHALL être testés contre un faux serveur HTTP local, sans
accès à internet : requête envoyée (chemin, en-têtes) et réponse interprétée, y compris les erreurs.

#### Scenario: Clé Groq refusée
- **WHEN** le serveur répond 401
- **THEN** l'adaptateur lève une erreur HTTP 401, que l'écran traduit en « service indisponible »

### Requirement: ViewModel du chat testé
Les tests unitaires SHALL couvrir le parcours d'une question écrite dans `ChatViewModel` avec de
faux ports : réponse affichée, articles chargés, consultation sauvegardée ; erreur 401 sans
« Réessayer » ; erreur réseau avec « Réessayer » qui aboutit.

#### Scenario: Réessayer après une coupure
- **WHEN** l'IA échoue une fois faute de réseau puis l'utilisateur touche « Réessayer »
- **THEN** la réponse s'affiche une seule fois, sans question en double

### Requirement: Interface testée
Des tests instrumentés Compose SHALL vérifier, sur émulateur ou téléphone, le tutoriel (« Suivant »
deux fois puis « Débuter l'expérience »), le menu des jeux (3 jeux, le choix est transmis) et
l'accueil Kids Zone (JOUER et toucher de la bulle transmis).

#### Scenario: Tutoriel complet
- **WHEN** le test touche « Suivant » deux fois puis « Débuter l'expérience »
- **THEN** la fin du tutoriel est signalée une fois
