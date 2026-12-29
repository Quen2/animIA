## Décisions

1. **Dictée** : le ViewModel expose `voiceDraft: String?` (texte final) en plus de `partialVoice`.
   `ChatInputBar` reçoit `liveText` (texte partiel, affiché tant que l'écoute dure) et
   `dictatedText` (texte final qu'il copie dans son état puis signale consommé). Le champ reste la
   seule source du texte envoyé.
2. **Permissions** : `rememberPermissionState(permission) { granted -> … }` d'Accompanist. Une action
   « en attente » est mémorisée au moment de la demande et lancée si la permission est accordée ;
   sinon `reportError(...)` avec le message d'explication.
3. **Cri** : succès → `startConsultation` (inchangé) ; échec ou modèle indisponible → message
   assistant dans le fil (comme la photo, US-06). Une exception pendant l'écoute est traitée comme
   « indisponible » si elle vient du chargement du modèle (erreur `UnsatisfiedLinkError` /
   `isAvailable` faux).
