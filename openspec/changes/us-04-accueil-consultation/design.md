## Contexte

Maquette : Figma « Deuxième consultation » (nœud `184:79`, 412 × 917). Éléments :
- fond « bg forest » (`286:2096`) : photo de forêt brumeuse verte, pleine page ;
- titre « AnimIA » (`184:80`) : Rubik ExtraBold, blanc, ombre portée, trait blanc de 256 dp dessous
  (`267:3057`) ;
- barre « Group 15 » (`184:405`) : 342 × 65, coins très arrondis, gris clair translucide ; icône
  `add_a_photo` à gauche, texte « Poser une question » gris, chevron à droite ;
- chenille (`318:2706`, déjà dans `res/drawable/mascot.xml`) ;
- barre de navigation « Navbar States » (`291:2942`), 309 dp de large, centrée, flottante ;
- double chevron sous la barre (`353:2288`).

Aujourd'hui, `ChatScreen` affiche toujours la barre de saisie à cinq boutons, et `ConsultationHome`
n'est qu'un contenu centré au-dessus.

## Décisions

### 1. Deux états dans `ChatScreen`, sans nouvelle route
« Accueil » si aucune conversation et pas en train d'écrire, sinon « Chat ». L'état « en train
d'écrire » est un `rememberSaveable` dans l'écran (pur état d'interface, le ViewModel n'a pas à le
connaître). Un `BackHandler` actif seulement en mode chat vide ramène à l'accueil. Pas de route de
navigation en plus : l'onglet Accueil reste un seul écran, ce qui garde le comportement de US-22.

### 2. `AskBar` : un composant, trois actions
`AskBar(onAsk, onCamera, onGallery, onVoice, onSound)`. Le texte n'est pas un vrai champ : c'est un
bouton qui ouvre le chat (évite deux champs de saisie synchronisés). Le chevron ouvre un
`DropdownMenu`. Les actions sont celles que `ChatScreen` passe déjà à `ChatInputBar` : on factorise
leurs lambdas pour ne pas dupliquer la gestion des permissions.

### 3. Image de fond
Exportée de Figma en PNG puis convertie en WebP (qualité ~80, ≤ 300 Ko) dans `drawable-nodpi`,
affichée en `ContentScale.Crop`. Pas de dégradé ajouté : la maquette est déjà claire et brumeuse.

### 4. Barre de navigation flottante
`AnimIABottomBar` garde sa logique ; seul le dessin change : largeur max 309 dp, centrée, marge
basse de 16 dp au-dessus de la barre système, coins arrondis, ombre légère, plus de bande pleine
largeur. Dans `AnimIAApp`, le contenu passe sous la barre (Box au lieu de Column) ; chaque écran
ajoute une marge basse égale à la hauteur de la barre là où il faut (liste du chat, saisie).

### 5. Titre
`AnimIATheme.typography.appTitle` en blanc avec `Shadow` (noir 25 %, décalage 0/4, flou 8), trait
blanc 2 dp × 256 dp. Le titre est un logotype : la règle de contraste 4,5:1 ne s'applique pas,
l'ombre suffit à le détacher du fond.

## Hors du ticket

- Le look du chat (bulles, heure, champ « Write your message ») : US-05.
- La réponse avec mascotte et « Une autre question ? » : US-09.
- Le double chevron sous la barre de navigation : son rôle n'est pas clair (défilement vers
  l'historique ?). Non affiché ; question posée à la designeuse, à reprendre avec US-13.

## Risques

- Image de fond lourde : surveiller la taille de l'APK (WebP ≤ 300 Ko).
- La barre flottante cache le bas du contenu des autres écrans si une marge est oubliée : vérifié
  sur Kids Zone et Réglages (écrans d'attente centrés, non concernés).
