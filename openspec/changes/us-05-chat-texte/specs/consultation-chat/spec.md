## ADDED Requirements

### Requirement: Fil de discussion complet
Le chat SHALL afficher toutes les questions et réponses de la consultation, dans l'ordre, dans une
liste qui défile, et descendre sur le dernier message quand un message arrive.

#### Scenario: Deux questions de suite
- **WHEN** l'utilisateur pose une question, reçoit la réponse, puis pose une deuxième question
- **THEN** les deux questions et les deux réponses sont visibles en remontant le fil, la dernière en bas

### Requirement: Bulles avec auteur et heure
Les messages de l'utilisateur SHALL être alignés à droite sur fond vert (`primary`) et texte blanc ;
ceux de l'IA à gauche sur fond gris clair (`neutral`), précédés de l'avatar chenille et du nom
« AnimIA ». Chaque bulle SHALL afficher son heure d'envoi au format HH:mm.

#### Scenario: Heure sous la bulle
- **WHEN** l'utilisateur envoie un message à 14 h 05
- **THEN** « 14:05 » s'affiche sous sa bulle

### Requirement: Réponses sans astérisques
Le texte des réponses SHALL interpréter `**gras**` et `*italique*` et MUST NOT afficher ces
astérisques. Un astérisque isolé (ex. « 5 * 3 ») reste affiché tel quel.

#### Scenario: Nom latin en italique
- **WHEN** la réponse contient « Le renard (*Vulpes vulpes*) »
- **THEN** elle s'affiche « Le renard (Vulpes vulpes) » avec « Vulpes vulpes » en italique

### Requirement: Barre de saisie du chat
La barre SHALL proposer : un bouton « + » (menu Galerie, Cri d'animal), un champ « Écris ton
message », un bouton appareil photo, et à droite le micro si le champ est vide ou « Envoyer » s'il
contient du texte. Toutes les cibles MUST faire au moins 48 dp et avoir un libellé TalkBack.

#### Scenario: Le micro devient Envoyer
- **WHEN** l'utilisateur tape un premier caractère
- **THEN** le bouton micro est remplacé par le bouton « Envoyer »
