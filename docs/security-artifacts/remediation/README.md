# Remédiation des vulnérabilités Tomcat

## Situation initiale

L'analyse Grype du SBOM initial a détecté 16 vulnérabilités :
- 10 Critical
- 6 High

La version de Tomcat embarquée était 11.0.29.

## Correction appliquée

La propriété `tomcat.version` dans `pom.xml` a été mise à jour de 11.0.29 vers 11.0.30.

La compilation et les tests Maven ont réussi avec `mvnw clean verify`.

## Vérification après correction

Un nouveau SBOM CycloneDX a été généré à partir du JAR corrigé, puis analysé avec Grype.

Résultat : aucune vulnérabilité détectée par Grype.

## Preuves

- `sbom-remediation.cyclonedx.json` : SBOM après correction.
- `grype-remediation.json` : rapport Grype après correction.

Les rapports initiaux de KAN-35 sont conservés séparément pour permettre la comparaison.

## Vérification de l'image Docker

Une nouvelle image `bank-account-service:devsecops-v7` a été construite avec le JAR corrigé.

Le scan Trivy a analysé :
- Le système Ubuntu 24.04 de l'image.
- Les dépendances Java du JAR.

Résultat : aucune vulnérabilité High ou Critical détectée dans les deux cibles.

Rapport : `trivy-v7.json`.
