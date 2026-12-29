## Why

US-32 demande des réponses de l'IA courtes (40 mots). Mesuré le 2026-12-29 sur 6 questions : 5 restent
sous 40 mots, mais les questions ouvertes (« Parle-moi du renard roux ») donnent une seule longue
phrase de 51 mots. La consigne seule ne suffit pas : il faut un garde-fou dans le code.

## What Changes

- Consigne de la réponse courte renforcée : 40 mots au maximum même pour une question ouverte, phrases
  courtes, nom latin en italique seulement.
- Nouvelle règle métier `ShortAnswer.clip` : si une réponse courte dépasse 45 mots, on garde les
  phrases entières qui tiennent ; si la première phrase dépasse à elle seule, on la coupe au dernier
  « ; » ou « , » avant la limite et on termine par « … ». Le bouton « Voir plus de détails » reste
  là pour la suite.
- Constaté dans l'émulateur : à « Parle-moi du renard roux », l'IA résumait les articles (SARS‑CoV‑2)
  au lieu de présenter l'animal. La consigne demande désormais une présentation pour les questions
  générales.
- La réponse détaillée, les résumés d'articles et les Fun Facts ne sont pas touchés.

## Capabilities

### New Capabilities
- `short-answers`: longueur maximale des réponses courtes.

### Modified Capabilities
Aucune.

## Impact

Nouveau : `domain/usecase/ShortAnswer.kt` (+ test). Modifiés : `AskAssistantUseCase.answer`,
`AssistantPrompts.BASE`.
