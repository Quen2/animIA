## Why

Une consultation disparaît dès qu'on en commence une autre ou qu'on ferme l'appli : impossible de
retrouver la réponse ou les articles sur un animal déjà identifié. La maquette prévoit un écran
« Historique » (sections « Photo » et « Recherche », cartes avec photo). US-13 (consulter), US-14
(rouvrir) et US-15 (supprimer) du backlog.

## What Changes

- Chaque consultation qui a reçu une réponse est enregistrée sur le téléphone, et mise à jour à
  chaque nouvelle réponse : animal, messages, articles, photo de l'animal.
- Nouvel écran « Historique », ouvert depuis l'accueil par le bouton « Historique » à double flèche
  (sous la barre « Poser une question ») : fond forêt, titre blanc, section « Photo » (photo ou cri)
  et section « Recherche » (question écrite ou dictée), cartes défilant horizontalement, plus récentes
  en premier.
- Toucher une carte rouvre la consultation telle qu'elle était, sans nouvel appel réseau.
- Chaque carte a un bouton « Supprimer » ; « Tout effacer » demande une confirmation.
- Historique vide : « Aucune consultation pour l'instant. Pose une question ou prends un animal en
  photo ! »

## Capabilities

### New Capabilities
- `historique`: enregistrement, consultation, réouverture et suppression des consultations.

### Modified Capabilities
Aucune.

## Impact

- Domaine : `SavedConsultation`, port `ConsultationHistory`.
- Données : `JsonFileConsultationHistory` (fichier JSON dans le stockage privé de l'appli) + test.
- UI : `ui/history/HistoryScreen.kt`, `HistoryViewModel` ; `ChatViewModel` (enregistrement,
  réouverture), `ConsultationHome` (bouton), `ChatScreen`, `AppContainer`.
