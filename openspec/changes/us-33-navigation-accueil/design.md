## Décisions

1. **`HorizontalPager` à la place du `NavHost`** : le glissement entre onglets est natif, chaque page
   reste composée (`beyondViewportPageCount = 2`), donc la conversation et la partie en cours sont
   gardées. La barre appelle `animateScrollToPage`. `BackHandler` ramène à la page 1 (Accueil).
2. **Glissement désactivé** quand le clavier est ouvert ou qu'un écran se pose par-dessus (réglages,
   article) : pas de changement de page par accident pendant la saisie.
3. **Réglages** : état `showSettings` dans `AnimIAApp`, écran posé par-dessus le pager.
4. **Saisie sur place** : l'Accueil et la conversation partagent le même `ChatInputBar`. Sans
   conversation, le champ est placé sous la mascotte ; avec conversation, il descend en bas. Plus
   d'état « writing » ni d'écran de chat vide.
5. **Palette Consultation sombre** (prélevée sur la maquette Agroverde) : fond `#141611`, surface de
   carte `#1B201A`, texte `#FFFFFF`, texte secondaire `#B5BAB0` (gris clair, 8,9:1 sur le fond), vert
   de marque `#8FD19E` pour les accents sur fond sombre (11:1). Boutons pilule blancs à texte sombre.
   Le vert de la charte (#2F8F5B) reste pour la mascotte et les illustrations.
6. **Barre de navigation** : pilule `#000000` à 55 % d'opacité, onglet actif = pilule blanche avec
   icône et libellé sombres, onglets inactifs = icône blanche. Plus d'encoche.
