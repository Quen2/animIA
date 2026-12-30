## 1. Code
- [x] 1.1 Démarrage sombre (thème, écran de démarrage Android 12+).
- [x] 1.2 Tutoriel : une bulle, sous le titre, chenille 200 dp.
- [x] 1.3 Accueil : marges du titre.
- [x] 1.4 « Nouvelle question » en pilule.
- [x] 1.5 Étiquette « Identifié : … » (photo et cri).
- [x] 1.6 Indicateur de chargement et avatar au style de l'app.
- [x] 1.7 Icône jouet pour la Kids Zone.
- [x] 1.8 Historique : annuler une suppression, boîte de dialogue aux couleurs de l'app.

## 2. Vérification
- [x] 2.1 Tests JVM et tests d'interface.
- [x] 2.2 Émulateur : démarrage, tutoriel, photo, historique.

## Notes de réalisation

- Démarrage : thème sombre (`animia_night` #141611) aussi pour l'écran de démarrage Android 12+ ; l'icône de l'app reste à refaire (US-43).
- Tutoriel : `OnboardingFlow.currentText` remplace la pile de bulles ; bulle en 18 sp sous le titre, chenille de 200 dp.
- « Identifié : Renard roux · Vulpes vulpes » et « Cri reconnu : … » : nouveau champ `ChatMessage.caption`, affiché à la place du texte envoyé à l'IA.
- Chargement : « La chenille regarde ta photo / cherche des articles / réfléchit… » sur fond sombre, annoncé par TalkBack ; avatar = chenille pendant le chargement de la photo.
- Historique : bandeau « « Renard roux » supprimé — Annuler » vérifié dans l'émulateur (la carte revient) ; boîte « Tout effacer » et bandeau aux couleurs de l'app.
- Vérifié : 110 tests JVM, 9 tests d'interface ; démarrage, tutoriel, photo, historique dans l'émulateur.
