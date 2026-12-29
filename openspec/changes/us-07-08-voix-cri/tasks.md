- [x] 1.1 ViewModel : `voiceDraft` au lieu d'envoyer ; messages assistant pour l'échec du cri.
- [x] 1.2 `ChatInputBar` : texte partiel en direct, texte final copié dans le champ.
- [x] 1.3 `ChatScreen` : permissions avec action en attente et message de refus.
- [x] 1.4 Build + tests ; émulateur : refus du micro → message ; cri → message dans le fil.

## Notes de réalisation (2026-12-28)
- Émulateur : refus du micro → message d'explication ; accord depuis « Cri d'animal » → l'écoute
  démarre sans retoucher le bouton ; modèle de sons indisponible (x86_64) → message d'AnimIA dans
  le fil. 21 tests OK.
- Ajouté en testant : les messages d'information d'AnimIA (`isInfo` : aucun animal, cri non
  reconnu, cri indisponible) ne sont pas envoyés à l'IA, n'affichent ni « Voir plus de détails » ni
  carte d'animal vide.
- À tester sur téléphone : la dictée (pas de service vocal sur l'émulateur) et un vrai cri.
