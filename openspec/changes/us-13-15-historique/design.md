## Décisions

1. **Fichier JSON plutôt que Room** : le projet n'a ni Room ni KSP ; l'historique est petit (dizaines
   d'entrées) et lu en entier. `kotlinx.serialization` est déjà utilisé. Le port
   `ConsultationHistory` (domaine) permet de passer à Room plus tard sans toucher l'UI (D de SOLID).
2. **Adaptateur** : `JsonFileConsultationHistory(file)` — DTO `@Serializable` dans `data/`, le domaine
   reste sans annotation. Lecture/écriture sous `Mutex` sur `Dispatchers.IO`, écriture atomique
   (fichier temporaire puis renommage). Fichier illisible → historique vide (pas de plantage).
   `observe(): Flow<List<SavedConsultation>>` via un `MutableStateFlow` chargé au premier accès.
   Limite : 100 consultations, les plus anciennes sont retirées.
3. **Enregistrement** : le `ChatViewModel` garde l'id et le type de la consultation en cours
   (photo/cri → PHOTO, sinon SEARCH) et enregistre après chaque réponse de l'IA. Les messages
   d'information et les URI de photo locales ne sont pas gardés (l'URI expire) : la vignette est la
   photo Wikipédia de l'animal.
4. **Réouverture** : `ChatViewModel.restore(saved)` reconstruit l'état et le contexte des articles
   pour l'IA (résumés des articles) : une question suivante reste dans le même sujet.
5. **Écran** : par-dessus l'accueil dans `ChatScreen` (comme l'article, US-12), car la réouverture
   agit sur le `ChatViewModel` de l'accueil. `HistoryViewModel` observe le port.
6. **Entrée** : le bouton à double flèche de l'accueil (maquette « Deuxième consultation ») ;
   l'écran « Articles » a la flèche inverse. Interprétation à confirmer avec la designeuse.
