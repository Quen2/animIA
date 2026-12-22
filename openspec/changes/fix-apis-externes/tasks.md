## 1. Modèles Groq

- [ ] 1.1 Créer `GroqModels` (CHAT = `openai/gpt-oss-120b`, VISION = `qwen/qwen3.8-27b`) et l'utiliser dans `GroqAssistantGateway` et `GroqVisionRecognizer` ; vérifier que `assembleDebug` passe et que les anciens noms n'apparaissent plus dans `app/src`
- [ ] 1.2 Vérifier dans l'émulateur qu'une question écrite reçoit une réponse en français (sinon ajuster `max_tokens`)

## 2. Wikipédia

- [ ] 2.1 Ajouter le paramètre `userAgent` à `RetrofitFactory` et l'utiliser pour les deux clients Wikipédia ; vérifier dans le logcat que les requêtes Wikipédia répondent 200

## 3. Repli nom latin

- [ ] 3.1 Appliquer la règle « pas les deux premiers mots d'une question plus longue » dans `FindQuestionSubjectUseCase` ; vérifier par des tests unitaires les 3 scénarios du spec (premier test du projet : ajoute JUnit + coroutines-test en `testImplementation`)

## 4. Vérification

- [ ] 4.1 Dans l'émulateur : « Parle-moi du renard roux » affiche une réponse, la photo de l'animal et des articles sur le renard ; une photo d'animal de la galerie est reconnue
- [ ] 4.2 `openspec validate fix-apis-externes --strict` passe ; PR `fix/apis-externes` vers `develop`
