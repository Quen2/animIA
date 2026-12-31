## ADDED Requirements

### Requirement: Animation par calques
La chenille SHALL animer séparément son corps, sa tête, ses yeux, sa bouche, ses lunettes et leurs reflets.

#### Scenario: Clignement
- **WHEN** la chenille est affichée au repos pendant 10 secondes
- **THEN** elle cligne des yeux au moins une fois, à intervalles irréguliers, et garde les yeux ouverts la plupart du temps

#### Scenario: Elle parle
- **WHEN** la chenille a l'humeur « parle »
- **THEN** sa bouche s'ouvre et se ferme avec des pauses

#### Scenario: Chevauchement
- **WHEN** le corps saute ou se balance
- **THEN** la tête suit avec un léger retard

### Requirement: Principes d'animation
Les mouvements SHALL respecter l'anticipation, l'écrasement à volume constant et les ralentis.

#### Scenario: Saut de joie
- **WHEN** la chenille saute (contente, fête ou toucher)
- **THEN** elle se tasse avant de décoller et s'écrase à l'atterrissage, sans changer de volume

### Requirement: Transitions entre humeurs
Le passage d'une humeur à l'autre SHALL se faire en douceur, sans saut de pose.

#### Scenario: Changement d'humeur
- **WHEN** l'humeur passe de « repos » à « réfléchit »
- **THEN** la pose glisse de l'une à l'autre en environ 0,3 seconde
