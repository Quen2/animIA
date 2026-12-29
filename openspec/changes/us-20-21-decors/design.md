## Décisions

1. **Données dans le domaine** : `KidsScene(habitat, title, animals)` et `KidsScenes.ALL` (3 scènes,
   3 animaux chacune, positions relatives dans la scène). `next` / `previous` en boucle et
   `withArticle(name)` (« le », « la », « l' ») sont des fonctions pures testées.
2. **Fond remplaçable** : `DecorBackground(habitat)` est le seul composant qui dessine le fond
   (dégradés ciel / sol). Les illustrations Figma s'y brancheront plus tard (une image par milieu)
   sans toucher à la scène ni aux animaux.
3. **Voix** : port `Speaker.say(text)` ; adaptateur `AndroidTextToSpeechSpeaker` (TextToSpeech,
   `Locale.FRENCH`), initialisé une fois dans le conteneur ; si la langue n'est pas disponible, il
   ne fait rien. Le domaine ne dépend pas d'Android.
4. **Photos** : `DecorViewModel` cherche les photos des 9 animaux en parallèle via
   `EncyclopediaRepository.findImage` et les garde en mémoire (une seule recherche par animal) ;
   pas de photo → initiale.
5. **Rebond** : `Animatable` d'échelle (1 → 1,25 → 1) au toucher ; bulle du nom au-dessus de la
   scène, remplacée à chaque toucher.
6. **Glissement** : `detectHorizontalDragGestures`, seuil de 80 px.
