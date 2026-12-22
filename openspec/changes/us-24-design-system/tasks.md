## 1. Couleurs et thèmes

- [x] 1.1 Créer `AnimIAColors` avec les palettes Consultation et Kids Zone (valeurs du spec) ; vérifier par un test unitaire que chaque valeur correspond au tableau du spec
- [x] 1.2 Réécrire `AnimIATheme(univers)` : `CompositionLocal` + `MaterialTheme` rempli, clair seulement ; vérifier par `@Preview` des deux univers côte à côte

## 2. Polices

- [x] 2.1 Vérifier la licence de Super Normal ; noter la décision (embarquée ou repli Rubik) dans ce fichier
  → Décision (2026-12-22) : auteur inconnu, aucune licence d'embarquement trouvée → repli Rubik ExtraBold pour l'interface de jeu
- [x] 2.2 Ajouter Rubik ExtraBold, Josefin Sans (Regular, Medium, SemiBold) et Super Normal (si autorisée) dans `res/font/` ; vérifier que `assembleDebug` passe
- [x] 2.3 Créer `AnimIATypography` (8 styles du spec, interlignage 100 %, lettres −1) branchée sur le thème ; vérifier par `@Preview` d'une planche de styles comparée à la capture Figma
  → Vérifié dans l'émulateur avec une planche jetable (polices, bulles, cartes, bouton, mascotte) : conforme

## 3. Composants partagés

- [x] 3.1 `DialogBubble` (variantes foncée/claire, pointe en bas à gauche, hauteur adaptée au texte) ; vérifier par `@Preview` avec un texte court et un texte de 4 lignes
- [x] 3.2 Refaire `ArticleCard` (3 tailles, repli sans photo, clic vers la source conservé) ; vérifier par `@Preview` des 3 tailles et du cas sans photo
- [x] 3.3 Créer `HistoryCard` (3 tailles, lien « voir les articles » en dépliée) ; vérifier par `@Preview` des 3 tailles
- [x] 3.4 Créer `KidsButton` (corail, capitales blanches, zone de toucher ≥ 48 dp) ; vérifier par `@Preview` sous le thème Kids Zone
- [x] 3.5 Exporter la mascotte de Figma en SVG, convertir en `res/drawable/mascot.xml` ; vérifier par `@Preview` de `Mascot` à 80 dp et 200 dp

## 4. Migration des écrans existants

- [x] 4.1 Remplacer tous les usages de l'ancienne palette par les rôles du thème, supprimer `Color.kt` ; vérifier que `assembleDebug` passe et qu'aucune des anciennes valeurs hex n'apparaît dans `app/src`
- [x] 4.2 Lancer l'app dans l'émulateur : accueil, question écrite, réponse + articles ; vérifier à l'œil que les écrans fonctionnent comme avant avec les nouvelles couleurs et la nouvelle mascotte
  → Accueil vérifié. Réponse IA non vérifiable tant que `fix-apis-externes` n'est pas fait (modèles Groq retirés)

## 5. Clôture

- [ ] 5.1 `openspec validate us-24-design-system --strict` passe ; PR `feature/US-24-design-system` vers `develop`
