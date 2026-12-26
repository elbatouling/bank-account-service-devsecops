# SBOM et sécurité de la chaîne logicielle

## 1. Génération du SBOM

Un SBOM (Software Bill of Materials) est un inventaire des composants utilisés dans une application.

Dans ce projet, Syft analyse le fichier JAR Spring Boot et génère un fichier au format CycloneDX JSON :

`sbom.cyclonedx.json`

Ce fichier permet notamment d'identifier les dépendances et leurs versions.

## 2. Rapport de vulnérabilités

Le SBOM décrit les composants, mais ne constitue pas à lui seul un rapport de vulnérabilités.

Un outil comme Grype peut analyser le SBOM et comparer les composants avec des bases de vulnérabilités connues (CVE).

Le rapport obtenu permet d'identifier les dépendances vulnérables et leur niveau de gravité.

## 3. Attestation de provenance

Une attestation de provenance apporte des informations vérifiables sur l'origine d'un artefact et les conditions de sa construction.

Elle permet notamment de relier un fichier généré à son dépôt source et à son workflow de compilation.

GitHub Actions propose la génération d'attestations d'artefacts pour renforcer la traçabilité de la chaîne logicielle.

## 4. Archivage dans GitHub Actions

Le pipeline génère le SBOM CycloneDX à partir du JAR compilé avec Syft.

Le fichier `sbom.cyclonedx.json` est ensuite publié comme artefact GitHub Actions sous le nom :

`bank-account-service-sbom`

Le JAR compilé est également archivé séparément sous le nom :

`bank-account-service-jar`

Les artefacts sont conservés pendant 7 jours.