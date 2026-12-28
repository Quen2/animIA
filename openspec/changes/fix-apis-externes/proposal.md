## Why

Testée dans l'émulateur le 2026-12-22, l'app ne répond plus du tout : Groq a retiré les deux modèles
qu'elle appelle (`llama-3.3-70b-versatile` et `meta-llama/llama-4-scout-17b-16e-instruct`, erreur
404 `model_not_found`), et Wikipédia refuse toutes ses requêtes (403) parce qu'elles ne s'identifient
pas. En plus, quand l'IA est en panne, le repli « nom latin » prend le début de la question
(« Parle moi… ») pour un nom d'espèce et ramène des articles hors sujet. Rien ne marche tant que ce
n'est pas corrigé : à faire avant les écrans.

## What Changes

- Chat et extraction du nom d'animal : passer au modèle Groq `openai/gpt-oss-120b`.
- Reconnaissance photo : passer au modèle Groq `qwen/qwen3.8-27b` (le seul modèle encore disponible
  qui accepte une image, testé).
- Regrouper les noms de modèles en un seul endroit, pour le prochain retrait.
- Identifier l'app auprès de Wikipédia (nom et version dans chaque requête, sans donnée personnelle).
- Repli « nom latin » : ne plus accepter deux mots en tête de question comme nom d'espèce, sauf si la
  question ne contient que ces deux mots.

## Capabilities

### New Capabilities
- `consultation-ia`: identification de l'animal (question, photo) et obtention des informations
  (réponse IA, articles, fiche et photo encyclopédiques). Spécifiée ici seulement sur les points
  corrigés ; la spec complète viendra avec US-04 à US-11.

### Modified Capabilities
Aucune.

## Impact

- `data/remote/groq/` (noms de modèles), `di/AppContainer.kt` (client Wikipédia),
  `domain/usecase/FindQuestionSubjectUseCase.kt` (repli nom latin).
- Aucun changement d'écran, de dépendance ni de clé.

## New Terms

- **Consultation** : une question posée par l'utilisateur (texte, voix, photo ou cri) et tout ce que
  l'app lui renvoie (réponse, articles, photo de l'animal). Terme déjà utilisé dans la maquette
  (« Première consultation », « Deuxième consultation »).
