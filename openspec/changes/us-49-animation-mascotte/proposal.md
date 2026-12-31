# US-49 — Animation de la chenille par calques

## Pourquoi
Audit `docs/AUDIT-ANIMATION-MASCOTTE.md` : l'animation de US-48 fait bouger le dessin d'un bloc, sans
clignement, sans bouche qui parle, sans anticipation ni chevauchement ; les humeurs changent d'un coup.

## Ce qui change
- `mascot.xml` découpé en groupes nommés (corps, tete, oeil_g, oeil_d, bouche, lunettes, reflet_g,
  reflet_d), rendu identique au pixel près.
- Squelette d'animation par calques (`MascotRig`), pur et testé : corps (respiration à volume constant,
  sauts avec anticipation et atterrissage), tête en retard sur le corps, lunettes qui rebondissent et
  remontées de temps en temps, clignements irréguliers, bouche qui parle avec des pauses, reflets.
- Transitions de 0,3 s entre humeurs ; réaction au toucher (saut et tête qui rebondit).
- Le brief Rive reprend l'architecture en calques parallèles.

## Hors périmètre
- Ondulation des anneaux (maillage Rive) et découpage de la variante « livre ».
