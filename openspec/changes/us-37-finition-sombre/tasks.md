- [x] 1.1 Variante de bulle NIGHT ; titres d'étape dans OnboardingFlow.
- [x] 1.2 Tutoriel : fond sombre, titre, pilule d'étape, bouton pilule blanc ; logotype discret.
- [x] 1.3 Test : boutons ≥ 48 dp ; tests existants à jour.
- [x] 1.4 Build + tests ; émulateur : 3 étapes et arrivée sur l'accueil, captures.

## Notes de réalisation (2026-12-29)
- Émulateur : 3 étapes (Bienvenue ! / Demande-moi tout / Découvre la science), bulles sombres, bouton
  pilule blanc, puis arrivée sur l'accueil. 105 tests JVM et 5 tests d'interface OK.
- Le test des onglets Kids (US-35) restait bloqué par les particules animées sans fin : il avance
  maintenant l'horloge à la main.
