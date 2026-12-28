- [x] 1.1 `SummarizeArticleUseCase` + consigne + tests.
- [x] 1.2 État et ViewModel : `openedArticle`, `articleSummaries`, ouverture, fermeture, réessai.
- [x] 1.3 `ArticleDetailScreen` + `ArticleCard(onClick)` + branchement dans `ChatScreen`.
- [x] 1.4 Build + tests ; émulateur : ouvrir un article, résumé, lien, Retour.

## Notes de réalisation (2026-12-28)
- Émulateur : question sur le renard → toucher « Susceptibility of Wild Canids to SARS-CoV-2. » →
  écran « Article » (photo, auteurs, revue, année) ; résumé en français en moins de 2 s ;
  Retour → fil, carte toujours visible. 23 tests OK (2 nouveaux : `SummarizeArticleUseCaseTest`).
- Non vérifiés sur l'émulateur : lien absent (tous les articles PubMed ont un lien) et ouverture
  du navigateur ; le code est le même chemin que l'ancien toucher sur la carte, protégé par `try`.
