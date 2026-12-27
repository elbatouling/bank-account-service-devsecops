# Modèle de menaces STRIDE (KAN-17) et surfaces exposées (KAN-39)

Base : code de `main` après la PR #9. Surfaces `/rest`, GraphQL et Swagger testées en local avec le profil prod.
Les niveaux (P = probabilité, I = impact : F faible, M moyen, E élevé) sont des propositions à valider en binôme.

## 1. Éléments à protéger
Données des comptes (solde, devise, type), code source, workflow CI, artefacts (JAR, image, SBOM, attestation), secrets.

## 2. Frontières de confiance
1. Client HTTP -> application (port 8082)
2. Application -> base H2 en mémoire
3. Poste développeur -> dépôt GitHub
4. GitHub Actions -> actions, outils et images tiers

## 3. Surfaces exposées (KAN-39)

| Surface | Profil par défaut | Profil prod (image Docker) |
|---|---|---|
| REST `/api/bankAccounts` (lecture, création, modification, suppression) | exposée, sans authentification | exposée, sans authentification |
| Spring Data REST `/rest/bankAccounts` | non exportée | non exportée |
| GraphQL `/graphql` | exposée, sans authentification, avec validation | idem |
| GraphiQL | activé | désactivé |
| Console H2 | activée | désactivée |
| Swagger / OpenAPI | activé | désactivé |

## 4. Menaces

| ID | STRIDE | Menace | P | I | Contrôle en place | À faire |
|---|---|---|---|---|---|---|
| T1 | Spoofing | Aucune authentification : n'importe qui peut se faire passer pour un utilisateur légitime | E | E | Aucun | Ajouter Spring Security |
| T2 | Elevation of privilege | Tout client peut créer, modifier ou supprimer un compte | E | E | Aucun | Autorisation par rôle |
| T3 | Tampering | `/rest/bankAccounts` contourne la validation | M | E | Corrigé : dépôt non exporté (testé, 404) | Ajouter un test automatisé |
| T4 | Tampering | Mutations GraphQL sans validation | M | E | Corrigé : `@Valid` (testé, requête refusée) | Ajouter un test automatisé |
| T5 | Tampering | Injection SQL dans une future requête construite par concaténation | F | E | Règle Semgrep `sql-concatenation`, blocage testé | Requêtes paramétrées |
| T6 | Repudiation | Aucune trace de qui a modifié ou supprimé un compte | M | M | Historique Git pour le code seulement | Journal d'audit applicatif |
| T7 | Information disclosure | Liste de tous les comptes accessible sans contrôle | E | E | Aucun | Authentification, filtrage par propriétaire |
| T8 | Information disclosure | Documentation de l'API publique via Swagger | F | F | Désactivé en profil prod (testé, 404) | Garder le profil prod au déploiement |
| T9 | Information disclosure | Secret commité dans le dépôt | M | E | Gitleaks dans le pipeline, blocage testé | Révoquer tout secret réel exposé |
| T10 | Denial of service | Aucune limite de requêtes, listes non paginées sur `/api` | M | M | Aucun | Pagination, limitation de débit |
| T11 | Tampering | Dépendance ou image de base vulnérable | M | E | Trivy (dépendances et image), CRITICAL/HIGH avec correctif | Mises à jour régulières |
| T12 | Tampering | Action ou outil tiers compromis dans le pipeline | M | E | Actions épinglées par SHA, permissions minimales | Épingler Semgrep et les images ; vérifier le script d'installation de Syft |
| T13 | Tampering | Code non relu ou non contrôlé fusionné dans `main` | M | E | Revue et cinq jobs obligatoires, administrateurs inclus | Vérifier régulièrement la règle |
| T14 | Spoofing | Artefact remplacé par une version non issue du pipeline | F | E | Attestation de provenance du JAR | Attester aussi l'image ; vérifier avant déploiement |
| T15 | Elevation of privilege | Prise de contrôle du conteneur avec les droits root | F | E | Utilisateur 10001 non privilégié | Système de fichiers en lecture seule, capacités retirées |

## 5. Priorités
T1, T2, T7 (absence d'authentification), puis T10.

## 6. Risques résiduels
L'application ne doit pas être déployée publiquement. Les scans ne couvrent que les vulnérabilités connues et les règles configurées.
