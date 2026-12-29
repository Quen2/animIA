## Décisions

1. **Nouveau rôle plutôt que changer `primary`** : la charte garde son vert pour tout ce qui est grand
   (titres, barres, icônes) ; seul le texte de taille normale bascule sur `primaryStrong`. Même teinte,
   luminosité −2 % : la différence se voit à peine.
2. **#297C4F** : la première nuance plus foncée qui dépasse 4,5:1 à la fois avec le blanc et sur la
   crème (calcul WCAG 2.1, luminance relative).
3. **Test** : `ContrastTest` calcule le rapport pour chaque paire réellement utilisée ; une nouvelle
   couleur trop claire fera échouer le build.
4. **Audit des zones de toucher** : `uiautomator dump` de chaque écran, éléments `clickable="true"`,
   seuil 48 dp × densité (2,625 sur le Pixel 6 → 126 px).
