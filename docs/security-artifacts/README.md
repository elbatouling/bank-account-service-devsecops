# Centralisation des artefacts de sécurité

## 1. Objectif

Ce dossier rassemble les preuves des contrôles de sécurité réalisés sur le projet `bank-account-service`.

Les rapports sont classés par catégorie pour faciliter leur consultation et leur vérification.

## 2. Inventaire des artefacts

| Catégorie | Outil / preuve | Résultat | Fichier |
|---|---|---|---|
| SAST | Semgrep | 0 finding sur le périmètre analysé | `sast/semgrep.sarif` |
| Secrets | Gitleaks | 0 secret détecté sur 16 commits | `secrets/gitleaks.json` |
| Dépendances | Grype | 16 vulnérabilités : 10 Critical et 6 High | `dependencies/grype-dependencies.json` |
| Docker | Trivy | 0 vulnérabilité HIGH ou CRITICAL sur les cibles analysées | `docker/trivy-v6.json` |
| SBOM | Syft | SBOM CycloneDX généré | `sbom/sbom.cyclonedx.json` |
| Provenance | GitHub Attestations | Attestation générée et vérifiée | `provenance/README.md` |
| Gates CI | GitHub Actions | Build, tests et provenance réussis | `gates/README.md` |

## 3. Analyse SAST

Semgrep a analysé 35 fichiers suivis par Git avec 211 règles exécutées.

Aucun finding n'a été détecté. Trois fichiers de plus de 1 MB et deux fichiers exclus par `.semgrepignore` n'ont pas été analysés.

Rapport : `sast/semgrep.sarif`.

## 4. Détection des secrets

Gitleaks a analysé 16 commits, soit environ 57 444 octets.

Aucun secret n'a été détecté dans l'historique analysé.

Rapport : `secrets/gitleaks.json`.

## 5. Analyse des dépendances

Grype 0.124.0 a analysé le SBOM CycloneDX généré avec Syft.

Résultats :
- 10 vulnérabilités Critical.
- 6 vulnérabilités High.
- Composants concernés : `tomcat-embed-core` et `tomcat-embed-websocket`, version 11.0.29.
- Version corrective Tomcat 11 indiquée : 11.0.30.

Les corrections sont indiquées comme disponibles par Grype, mais elles ne sont pas encore appliquées au projet.

Rapport : `dependencies/grype-dependencies.json`.

## 6. Analyse de l'image Docker

L'image `bank-account-service:devsecops-v6` a été analysée avec Trivy.

Aucune vulnérabilité HIGH ou CRITICAL n'a été détectée dans les cibles Ubuntu et Java analysées.

Rapport : `docker/trivy-v6.json`.

Ce résultat ne signifie pas qu'aucune vulnérabilité de sévérité inférieure n'existe.

## 7. SBOM

Le workflow GitHub Actions utilise Syft pour générer un SBOM au format CycloneDX JSON.

- Artefact GitHub Actions : `bank-account-service-sbom`.
- Durée de conservation configurée : 7 jours.
- Copie du rapport : `sbom/sbom.cyclonedx.json`.

## 8. Provenance

Une attestation de provenance SLSA a été générée pour le JAR sur la branche `main`.

- Dépôt : `elbatouling/bank-account-service-devsecops`.
- Run GitHub Actions : `52013731686`.
- SHA-256 : `a8c8c611595914f44710e3315870284670bb042f307bae876d35df4a70bcfb77`.
- Vérification du JAR original : réussie avec `gh attestation verify`.
- JAR modifié : aucune attestation correspondante à sa nouvelle empreinte.

[Consulter l'attestation GitHub](https://github.com/elbatouling/bank-account-service-devsecops/attestations/87232208).

Le JAR n'est pas conservé dans le dépôt Git afin d'éviter d'y ajouter un fichier volumineux.

## 9. Résultats CI

L'exécution GitHub Actions `52013731686` sur `main` s'est terminée avec succès.

- Build and Test : Success.
- Generate JAR provenance : Success.
- Artefacts générés : JAR et SBOM.

Semgrep, Gitleaks et Grype ont été exécutés séparément. Ils ne sont pas encore intégrés comme gates dans le workflow CI.

Détails : `gates/README.md`.

## 10. Remarque

Ces rapports représentent les résultats des analyses réalisées à un instant donné et dans leur périmètre respectif.

Les vulnérabilités détectées par Grype nécessitent une action de remédiation distincte.

Aucune valeur de secret, clé privée ou donnée sensible ne doit être publiée dans ce dossier.
