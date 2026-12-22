## 1. Modèles Groq

- [x] 1.1 Créer `GroqModels` (CHAT = `openai/gpt-oss-120b`, VISION = `qwen/qwen3.8-27b`) et l'utiliser dans `GroqAssistantGateway` et `GroqVisionRecognizer` ; vérifier que `assembleDebug` passe et que les anciens noms n'apparaissent plus dans `app/src`
- [x] 1.2 Vérifier dans l'émulateur qu'une question écrite reçoit une réponse en français (sinon ajuster `max_tokens`)
  → Réponse courte ≈ 105 jetons, réponse détaillée ≈ 760 : limite montée de 800 à 1 500. Photo : 26 jetons, 120 suffisent

## 2. Wikipédia

- [x] 2.1 Ajouter le paramètre `userAgent` à `RetrofitFactory` et l'utiliser pour les deux clients Wikipédia ; vérifier dans le logcat que les requêtes Wikipédia répondent 200
  → Fait. Le User-Agent est en ASCII (un accent fait planter OkHttp). Les images de Wikimedia exigent aussi le User-Agent : Coil utilise le même client (`AnimIAApplication`)

## 3. Repli nom latin

- [x] 3.1 Appliquer la règle « pas les deux premiers mots d'une question plus longue » dans `FindQuestionSubjectUseCase` ; vérifier par des tests unitaires les 3 scénarios du spec (premier test du projet : ajoute JUnit + coroutines-test en `testImplementation`)

## 4. Vérification

- [x] 4.1 Dans l'émulateur : « Parle-moi du renard roux » affiche une réponse, la photo de l'animal et des articles sur le renard ; une photo d'animal de la galerie est reconnue
  → Vérifié le 2026-12-22 : réponse, photo Wikipédia, 30 articles « Vulpes vulpes » ; photo de renard reconnue
- [ ] 4.2 `openspec validate fix-apis-externes --strict` passe ; PR `fix/apis-externes` vers `develop`
