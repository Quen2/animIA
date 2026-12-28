## Décisions

1. **Pas de maquette** : on reprend l'habillage de l'écran « Historique » pour rester cohérent ;
   à revoir avec la designeuse (US-32).
2. **État des permissions** : `ContextCompat.checkSelfPermission`, relu sur `ON_RESUME` via un
   `LifecycleEventObserver` (l'utilisateur revient des réglages du téléphone).
3. **« Gérer »** : `Settings.ACTION_APPLICATION_DETAILS_SETTINGS` avec `package:<id>`. Plus fiable
   qu'une nouvelle demande, qu'Android ignore après deux refus.
4. **Version** : `BuildConfig.VERSION_NAME`, jamais écrite en dur.
5. Pas de ViewModel : l'écran n'a ni logique métier ni état à garder.
