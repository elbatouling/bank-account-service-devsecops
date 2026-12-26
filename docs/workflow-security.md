# Durcissement du workflow GitHub Actions

Le workflow CI a été renforcé afin de limiter les risques liés à son exécution.

## 1. Principe du moindre privilège

La permission `contents: read` est définie explicitement au niveau du workflow et du job.

Le `GITHUB_TOKEN` dispose uniquement des droits de lecture du contenu du dépôt. Le workflow n'a pas besoin de droits d'écriture pour compiler, exécuter les tests et publier un artefact.

## 2. Protection des identifiants Git

L'option `persist-credentials: false` est activée dans l'étape checkout.

Elle évite de conserver les identifiants Git fournis par GitHub Actions dans la configuration Git locale après le téléchargement du dépôt.

## 3. Épinglage des actions par SHA

Les actions externes sont référencées par leur SHA complet plutôt que par un tag mutable.

- actions/checkout : v4.2.2
- actions/setup-java : v4.7.0
- actions/upload-artifact : v4.6.2

Cette mesure garantit l'utilisation des commits précisément sélectionnés et réduit le risque de modification non contrôlée d'une action référencée par un tag.

## 4. Déclencheurs du workflow

Le workflow utilise les événements `push` et `pull_request`.

L'événement `pull_request_target` n'est pas utilisé afin d'éviter d'exécuter du code provenant d'une Pull Request non fiable dans le contexte privilégié du dépôt cible.

## 5. Vérification

Après modification, le workflow doit être exécuté sur GitHub Actions.

Les vérifications attendues sont :
- compilation Maven réussie ;
- tests réussis ;
- génération et publication de l'artefact JAR ;
- absence de références d'actions non épinglées par SHA.
