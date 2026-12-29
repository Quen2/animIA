## ADDED Requirements

### Requirement: Dictée dans le champ
Pendant l'écoute, le texte reconnu SHALL s'afficher en direct dans le champ de saisie ; à la fin, il
y reste sans être envoyé, pour que l'utilisateur le corrige puis touche « Envoyer ».

#### Scenario: Dicter puis corriger
- **WHEN** l'utilisateur dicte « parle-moi du lynx »
- **THEN** le champ contient « parle-moi du lynx », rien n'est envoyé, et le bouton « Envoyer » est
  proposé

### Requirement: Permissions expliquées
Toucher micro, cri ou appareil photo sans la permission SHALL la demander ; si elle est accordée,
l'action démarre aussitôt ; si elle est refusée, un message explique le besoin et renvoie aux
réglages du téléphone.

#### Scenario: Refus du micro
- **WHEN** l'utilisateur refuse l'accès au micro
- **THEN** le message « Sans accès au micro, je ne peux pas t'écouter. Tu peux l'autoriser dans les
  réglages du téléphone. » s'affiche

#### Scenario: Accord de l'appareil photo
- **WHEN** l'utilisateur accorde l'accès à l'appareil photo après avoir touché l'icône
- **THEN** l'appareil photo s'ouvre sans qu'il ait à retoucher l'icône

### Requirement: Cri dans le fil
Le résultat de l'écoute d'un cri SHALL apparaître dans le fil : en cas de succès, la consultation
démarre sur l'animal entendu ; sinon AnimIA répond « Je n'ai pas reconnu de cri d'animal. Approche-toi
du son et réessaie. », ou « La reconnaissance des cris n'est pas disponible sur cet appareil. » si le
modèle ne peut pas être chargé.

#### Scenario: Aucun cri reconnu
- **WHEN** l'écoute ne reconnaît aucun animal
- **THEN** AnimIA répond dans le fil « Je n'ai pas reconnu de cri d'animal. Approche-toi du son et
  réessaie. »
