- [x] 1.1 `imageUri` sur `ChatMessage` ; historique sans messages vides.
- [x] 1.2 Flux photo : bulle immédiate, légende après identification, réponse « aucun animal ».
- [x] 1.3 `MessageBubble` : image dans la bulle utilisateur.
- [x] 1.4 Build + tests ; émulateur : galerie → renard (photo + légende + réponse).

## Notes de réalisation (2026-12-28)
- Émulateur : galerie → photo du renard visible aussitôt dans le fil avec l'indicateur, puis
  légende « J'ai pris en photo : Renard roux (Vulpes vulpes)… » (nom latin en italique), réponse
  et 30 articles. 21 tests OK.
- Non testé sur l'émulateur : appareil photo (pas de caméra virtuelle active) et « aucun animal »
  (le modèle local ne se charge pas en x86_64, la vision en ligne reconnaît toujours quelque chose
  sur nos photos de test). À tester sur téléphone avec une photo de paysage.
