## Décisions

1. `ChatMessage.imageUri: String?`. La bulle photo est ajoutée avant l'identification avec un texte
   vide ; son texte est rempli quand l'animal est reconnu (`startConsultation` met à jour ce message
   au lieu d'en ajouter un).
2. L'historique envoyé à l'IA ignore les messages au texte vide (photo pas encore légendée).
3. Image affichée avec Coil (`AsyncImage`), coins 16 dp, `ContentScale.Crop`, hauteur max 260 dp.
   L'URI vient de la caméra (FileProvider, cache de l'appli) ou du sélecteur Android (permission
   valable pendant la session) : suffisant tant que l'historique n'est pas sauvegardé (US-13
   devra copier l'image).
4. « Aucun animal » devient une réponse d'AnimIA (message assistant), sans « Réessayer ».
