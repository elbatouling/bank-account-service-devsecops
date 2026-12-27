# Scénarios de sécurité (KAN-34)

Tous les tests ont été faits sur notre dépôt, avec des données et des secrets fictifs, sans déploiement public.

## S1. Injection SQL
- **Risque :** lecture ou modification non autorisée de la base.
- **Outil / configuration :** Semgrep, `p/java` et règle `.semgrep/rules.yml` (`sql-concatenation`), option `--error`.
- **Procédure :** sur `lab/sqli` (jamais fusionnée), ajout de `SearchController` avec une requête concaténée, puis push.
- **Résultat :** run #9, job SAST en échec, provenance non générée.
- **Impact :** exploitable sur `/lab/search?currency=` si le code avait été livré (non exploité pendant le test).
- **Correction :** requête paramétrée (`currency = ?`), commit 4407c4a.
- **Re-test :** job SAST réussi.
- **Preuves :** `avant/sqli-pipeline-rouge.png`, `avant/sqli-detail.png`, `apres/sqli-pipeline-vert.png`.

## S2. Secret dans le dépôt
- **Risque :** réutilisation d'une clé par toute personne ayant accès à l'historique.
- **Outil / configuration :** Gitleaks 8.30.1, historique complet (`fetch-depth: 0`), valeurs masquées (`--redact`).
- **Procédure :** commit d'une clé inventée dans `config-lab.properties` sur `lab/secret-ci`.
- **Résultat :** run #15, job Secrets en échec.
- **Impact :** un secret réel devrait être considéré comme compromis.
- **Correction :** suppression de la branche de test. Pour un secret réel : révocation et rotation d'abord, puis nettoyage de l'historique.
- **Re-test :** run #7 relancé, job Secrets réussi.
- **Preuves :** `avant/secret-pipeline-rouge.png`, `avant/secret-detail.png`, `apres/secret-pipeline-vert.png`.

## S3. Dépendances vulnérables
- **Risque :** exploitation d'une faille connue d'une bibliothèque.
- **Outil / configuration :** Trivy 0.69.3 sur le projet.
- **Procédure :** scan avec Spring Boot 4.0.8.
- **Résultat :** 19 vulnérabilités (5 CRITICAL, 10 HIGH, 4 MEDIUM), dont Tomcat et Jackson.
- **Impact :** dépend de chaque CVE ; l'exploitabilité dans notre application n'a pas été démontrée.
- **Correction :** Spring Boot 4.0.10 et suppression d'une dépendance GraphQL en double.
- **Re-test :** 0 vulnérabilité, 7 tests réussis.
- **Complément :** une analyse Grype ultérieure (Houda) a signalé 16 vulnérabilités sur Tomcat 11.0.29, corrigées en 11.0.30. Voir `docs/security-artifacts/remediation/`.
- **Preuves :** rapport Trivy « avant » à ajouter dans `avant/` ; `apres/trivy-apres.txt`, `apres/trivy-apres.png`.

## S4. Image Docker non durcie
- **Risque :** conteneur exécuté en root avec des outils de construction inutiles.
- **Outil / configuration :** Docker, Trivy (image), job `image` du pipeline.
- **Procédure :** comparaison d'une image naïve (`avant/Dockerfile.avant`) avec le Dockerfile du projet.
- **Résultat :** avant : root, 1,12 Go. Après : utilisateur 10001, 584 Mo.
- **Impact :** une compromission de l'application donnerait plus de moyens à l'attaquant.
- **Correction :** construction en deux étapes, image JRE, utilisateur non privilégié.
- **Re-test :** 0 vulnérabilité CRITICAL ou HIGH sur l'image durcie. Les vulnérabilités de l'image « avant » n'ont pas été mesurées.
- **Preuves :** `apres/docker-comparaison.png`, `apres/trivy-image.txt`, `apres/pipeline-image.png`.

## S5. Contournement de la validation
- **Risque :** enregistrement de données bancaires invalides.
- **Outil / configuration :** tests manuels en local sur le conteneur (profil prod).
- **Procédure :** création d'un compte avec un solde de -500 par `/api`, `/rest` et `/graphql`.
- **Résultat :** refus par `/api` (400), acceptation par `/rest` (201) et par GraphQL.
- **Impact :** données incohérentes, sans authentification.
- **Correction :** `exported = false` sur le dépôt Spring Data ; `@Valid` sur les mutations GraphQL.
- **Re-test :** `/api` 400, `/rest` 404, GraphQL refuse (`ConstraintViolationException`).
- **Limite :** aucun des scanners du pipeline n'avait signalé cette faille ; aucun test automatisé ne la couvre encore.
- **Preuves :** `avant/validation-*.png`, `apres/validation-*.png`.

## Comparaison avant / après

| Scénario | Avant | Après |
|---|---|---|
| S1 Injection SQL | pipeline rouge | pipeline vert |
| S2 Secret | pipeline rouge | pipeline vert |
| S3 Dépendances (Trivy) | 19 vulnérabilités | 0 |
| S4 Image | root, 1,12 Go | UID 10001, 584 Mo |
| S5 Validation | 2 voies sur 3 acceptent -500 | 3 voies sur 3 refusent |
