## Purpose

Donner à tous les écrans d'AnimIA les mêmes couleurs, polices et composants visuels, fidèles à la
page « Charte graphique » de la maquette Figma, pour l'univers Consultation comme pour l'univers
Kids Zone.

## ADDED Requirements

### Requirement: Palette de l'univers Consultation
Les écrans de l'univers Consultation SHALL utiliser uniquement les couleurs de la charte
(variables Figma) :

| Rôle | Couleur | Variable Figma |
|------|---------|----------------|
| Fond principal (vert) | `#2F8F5B` | normal bg |
| Fond secondaire (crème) | `#FFF2DD` | secondary normal bg |
| Vert d'accent | `#38AC6D` | green var |
| Vert clair | `#57B060` | light green |
| Vert très clair | `#B7E3B4` | light green second |
| Blanc cassé | `#FFFBF5` | — |
| Gris neutre | `#F4F4F4` | — |

#### Scenario: Écran de consultation
- **WHEN** l'utilisateur ouvre un écran de l'univers Consultation
- **THEN** chaque couleur de fond, de bouton et de bulle visible fait partie de cette palette (le texte noir/blanc et les photos exceptés)

#### Scenario: Plus de vert provisoire
- **WHEN** on cherche dans le code les anciennes couleurs (`#2E7D32`, `#66BB6A`, `#E8F5E9`, `#C8E6C9`, `#1B5E20`)
- **THEN** aucune n'est encore utilisée

### Requirement: Palette de l'univers Kids Zone
Les écrans de l'univers Kids Zone SHALL utiliser la palette Kids de la charte :

| Rôle | Couleur | Variable Figma |
|------|---------|----------------|
| Fond 1 (prune) | `#610A3C` | Background kids 1 |
| Fond 2 (bleu ardoise) | `#4B5674` | Background kids 2 |
| Fun Fact (pêche) | `#FAD29E` | Fun fact |
| Bouton 1 (corail) | `#F3A18A` | button kids 1 |
| Bouton 2 (cyan) | `#B3ECF2` | button kids 2 |
| Accent (abricot) | `#FDD2A7` | FDD2A7 |

#### Scenario: Thème Kids Zone appliqué
- **WHEN** un écran de la Kids Zone s'affiche
- **THEN** ses fonds, boutons et bulles utilisent cette palette et aucune couleur de l'univers Consultation

### Requirement: Typographie
Les textes SHALL utiliser les styles de la charte, chacun avec un interlignage de 100 % et un
espacement de lettres de −1 :

| Style | Police | Graisse | Taille |
|-------|--------|---------|--------|
| Titre de l'app (« AnimIA ») | Rubik | ExtraBold (800) | 48 sp |
| Titre (Consultation) | Roboto | SemiBold (600) | 20 sp |
| Sous-titre (Consultation) | Roboto | Medium (500) | 15 sp |
| Description (Consultation) | Roboto | Regular (400) | 11 sp |
| Titre (Kids Zone) | Josefin Sans | SemiBold (600) | 20 sp |
| Sous-titre (Kids Zone) | Josefin Sans | Medium (500) | 16 sp |
| Description (Kids Zone) | Josefin Sans | Regular (400) | 12 sp |
| Interface de jeu (Kids Zone) | Super Normal | Regular (400) | 16 sp |

#### Scenario: Titre de l'app
- **WHEN** l'écran d'accueil de consultation affiche « AnimIA »
- **THEN** le texte est en Rubik ExtraBold 48 sp

#### Scenario: Polices disponibles hors ligne
- **WHEN** l'app est lancée sans connexion internet
- **THEN** toutes les polices de la charte s'affichent quand même (aucune police n'est téléchargée)

#### Scenario: Taille de texte du téléphone
- **WHEN** l'utilisateur a agrandi la taille du texte dans les réglages Android
- **THEN** les textes de l'app grandissent en proportion

### Requirement: Deux thèmes
L'app SHALL proposer un thème Consultation (par défaut) et un thème Kids Zone. Un écran SHALL
appliquer l'un ou l'autre en entier, couleurs et polices ensemble, sans mélange au sein d'un même
écran.

#### Scenario: Thème par défaut
- **WHEN** l'app démarre
- **THEN** le thème Consultation est appliqué

#### Scenario: Entrée dans la Kids Zone
- **WHEN** un écran déclare le thème Kids Zone
- **THEN** tous ses composants partagés (bulle de dialogue, bouton…) prennent les couleurs et polices Kids sans réglage écran par écran

### Requirement: Bulle de dialogue
Le système SHALL fournir une bulle de dialogue (composant Figma « Dialog component ») : encadré aux
coins arrondis avec une pointe triangulaire en bas à gauche, texte centré, en deux variantes
**foncée** (fond vert principal, texte blanc) et **claire** (fond vert très clair, texte blanc).

#### Scenario: Mascotte qui parle
- **WHEN** un écran affiche une bulle de dialogue au-dessus de la mascotte
- **THEN** la pointe de la bulle est dirigée vers la mascotte, en bas à gauche

#### Scenario: Texte long
- **WHEN** le texte de la bulle dépasse une ligne
- **THEN** la bulle s'agrandit en hauteur pour tout afficher, sans couper le texte

### Requirement: Carte article
Le système SHALL fournir une carte article (composant Figma « article card ») : photo en haut aux
coins supérieurs arrondis, puis titre et extrait sur fond blanc avec une ombre douce, en trois
tailles : **compacte** (extrait sur 2 lignes), **moyenne** (extrait sur 3 lignes) et **dépliée**
(extrait complet).

#### Scenario: Toucher une carte
- **WHEN** l'utilisateur touche une carte article
- **THEN** la source de l'article s'ouvre dans le navigateur, comme aujourd'hui

#### Scenario: Article sans photo
- **WHEN** l'article n'a pas de photo
- **THEN** la zone photo affiche un fond vert très clair avec une icône d'animal, et la carte garde sa forme

### Requirement: Carte historique
Le système SHALL fournir une carte historique (composant Figma « histo card ») : photo en haut, titre
et résumé en dessous, en trois tailles : **compacte**, **moyenne** et **dépliée**, la taille dépliée
ajoutant un lien souligné « voir les articles ».

#### Scenario: Carte dépliée
- **WHEN** une carte historique est affichée en taille dépliée
- **THEN** le lien « voir les articles » est visible sous le résumé et réagit au toucher

### Requirement: Bouton Kids Zone
Le système SHALL fournir le bouton de la Kids Zone (composant Figma « Boutton ») : rectangle aux
coins légèrement arrondis, fond corail, libellé blanc en capitales.

#### Scenario: Bouton JOUER
- **WHEN** un écran de la Kids Zone affiche un bouton « Jouer »
- **THEN** il apparaît en corail avec le libellé « JOUER » en blanc capitales

#### Scenario: Zone de toucher
- **WHEN** l'enfant touche le bouton
- **THEN** la zone de toucher mesure au moins 48 dp de haut, même si le dessin est plus petit

### Requirement: Mascotte
L'app SHALL afficher la mascotte de la maquette (chenille verte à lunettes, composant Figma
« Mascotte ») partout où une mascotte apparaît, nette à toutes les tailles d'écran.

#### Scenario: Écran d'accueil
- **WHEN** l'écran d'accueil de consultation s'affiche
- **THEN** la mascotte visible est la chenille à lunettes, et non l'ancienne illustration
