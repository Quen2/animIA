## 1. Code
- [x] 1.1 Dictée : délai 8 s, messages « rien entendu » unifiés.
- [x] 1.2 Cri : disponibilité au démarrage, tuile grisée, menu « + », pas de demande de micro.
- [x] 1.3 Conversation : messages de l'app au style chenille.
- [x] 1.4 Résumé d'article : refus filtré, consigne de l'IA renforcée, texte de repli.
- [x] 1.5 Photos : filtre des mosaïques de races.

## 2. Vérification
- [x] 2.1 Tests JVM (refus, filtre photo, cri indisponible).
- [x] 2.2 Émulateur : dictée muette, cri, photo non reconnue, article, chat.

## Notes de réalisation

- Dictée : délai de 8 s relancé à chaque parole entendue ; tous les cas « rien entendu » donnent le même message. Vérifié dans l'émulateur (micro muet) : arrêt seul et message après 8 s.
- Cri : le modèle est chargé en arrière-plan au démarrage. Sur l'émulateur : tuile grisée « indisponible », message sans demande de micro.
- Une seule voix : `ChenilleSays` sert à la réponse et aux messages d'information (« La chenille »).
- Résumé : consigne renforcée (« ne réponds jamais que tu manques d'informations ») et refus filtré ; vérifié sur l'article qui affichait le refus.
- Photos : la photo de la fiche Wikipédia n'était pas filtrée, seul le repli l'était. Filtre appliqué à la lecture ; « chat » montre maintenant un siamois (Wikipédia anglais).
- Trouvé en vérifiant : une image sans animal (scène pixel de la caméra de l'émulateur) était identifiée « Ours vert ». La consigne de vision demandait d'identifier « même si la photo est de mauvaise qualité » ; elle demande maintenant N/A quand aucun animal réel n'est reconnaissable. Testée sur l'image pixel (N/A) et le renard (100 %).
