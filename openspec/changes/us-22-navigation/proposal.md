## Why

L'app n'a qu'un écran : la barre du bas est dessinée mais ses boutons ne mènent nulle part. Les
deux pistes du plan (Consultation / Historique / Réglages d'un côté, Kids Zone de l'autre) ont
besoin d'un point d'entrée commun pour brancher leurs écrans sans se marcher dessus (US-22,
priorité 🔴, étape 1 du plan).

## What Changes

- Ajouter la navigation entre écrans (Navigation Compose) avec trois destinations :
  **Accueil** (consultation), **Kids Zone** (globe central), **Réglages**.
- Refaire la barre du bas selon le composant Figma « Navbar States » : barre arrondie, l'entrée
  active sort de la barre dans un rond posé dans une encoche, les autres restent en icônes.
- Kids Zone et Réglages affichent un écran d'attente tant que US-16 et US-23 ne sont pas faites.
- La Kids Zone s'affiche dans l'univers Kids (couleurs et barre aux couleurs Kids).
- Retour Android : depuis Kids Zone ou Réglages, revient à l'Accueil ; depuis l'Accueil, quitte l'app.
- La conversation en cours est conservée quand on change d'onglet et qu'on revient.

## Capabilities

### New Capabilities
- `navigation`: destinations de l'app, barre de navigation principale et comportement du retour.

### Modified Capabilities
_Aucune._

## Impact

- `ui/navigation/` : graphe de navigation, nouvelle barre du bas, écrans d'attente.
- `MainActivity` : affiche le graphe au lieu de `ChatScreen` directement.
- `ui/consultation/ChatScreen` : ne dessine plus la barre du bas lui-même.
- Dépendance ajoutée : `androidx.navigation:navigation-compose`.
- S'appuie sur la charte (US-24, PR #2) : à coder une fois cette PR fusionnée dans `develop`.
