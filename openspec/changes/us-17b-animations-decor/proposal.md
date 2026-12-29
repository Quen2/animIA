## Why

US-17 demande des « animations légères (flocons, animaux) — optionnel mais souhaité » dans l'accueil
Kids Zone. Les décors (US-20) sont en place mais immobiles. Ces animations ne dépendent pas des
illustrations Figma : elles se superposent au fond, quel qu'il soit.

## What Changes

- **Neige** : flocons blancs qui tombent en continu, en oscillant.
- **Forêt** : quelques feuilles qui tombent en tournant.
- **Savane** : deux nuages qui traversent lentement le ciel.
- **Animaux** : léger mouvement de « respiration » (montée et descente de quelques dp), décalé d'un
  animal à l'autre.
- Les animations s'arrêtent quand le réglage Android « Supprimer les animations » est activé
  (accessibilité) et ne captent pas les touchers.
- Utilisé dans l'accueil Kids Zone et dans « Cherche et trouve ».

## Capabilities

### New Capabilities
- `decor-animations`: animations légères des décors de la Kids Zone.

### Modified Capabilities
Aucune.

## Impact

Nouveaux : `ui/kidszone/decor/DecorParticles.kt` (calcul pur + dessin), test du calcul. Modifiés :
`DecorScene`, `AnimalMedallion`, `SeekScreen`.
