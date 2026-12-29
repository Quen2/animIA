## Why

Étape 3 du plan (US-25 à US-30) : combler les trous de tests. Les règles de jeu, l'historique et
la reconnaissance photo sont testés ; il manque les parseurs, deux cas d'usage, les adaptateurs
réseau, le ViewModel du chat et l'interface.

## What Changes

- **Parseurs** : `LabeledAnswer` (réponses « CLÉ: valeur » de l'IA), `PubMedParser` (résumés JSON,
  découpage des abstracts).
- **Cas d'usage** : `AskAssistantUseCase` (consignes, réponse détaillée), `LoadAnimalKnowledgeUseCase`
  (articles, repli encyclopédie, photo).
- **Adaptateurs avec faux serveur** (MockWebServer) : Groq (réponse, clé refusée 401), PubMed
  (recherche → résumés → abstracts), Wikipédia (carte écartée, repli sur l'anglais).
- **ViewModel du chat** : question → réponse, articles et sauvegarde dans l'historique ; erreur 401 →
  message sans « Réessayer » ; pas de réseau → « Réessayer » → réponse.
- **Interface (tests instrumentés, sur émulateur)** : tutoriel (3 étapes puis fin), menu des jeux
  (3 jeux, choix), accueil Kids Zone (JOUER, bulle).
- `PhotoLoader` devient une interface (implémentation `AndroidPhotoLoader`) pour pouvoir le
  remplacer dans les tests. Aucun changement visible dans l'appli.

## Capabilities

### New Capabilities
- `tests`: couverture de tests de l'appli.

### Modified Capabilities
Aucune.

## Impact

Nouveaux tests dans `app/src/test` et `app/src/androidTest`. Dépendances de test : MockWebServer,
Compose UI test, AndroidX Test runner. `PhotoLoader` → interface + `AndroidPhotoLoader`.
