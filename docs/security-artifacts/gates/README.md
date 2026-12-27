# Résultats des contrôles CI

## Exécution analysée

- Run GitHub Actions : `52013731686`
- Dépôt : `elbatouling/bank-account-service-devsecops`
- Branche : `main`
- Événement : `push`
- Résultat global : `success`

## Jobs exécutés

| Job | Résultat |
|---|---|
| Build and Test | Success |
| Generate JAR provenance | Success |

## Artefacts générés

- `bank-account-service-jar`
- `bank-account-service-sbom`

## Observations

Les deux jobs de cette exécution ont réussi.

Le workflow actuel vérifie la compilation et les tests, génère le SBOM et produit l'attestation de provenance.

Semgrep, Gitleaks et Grype ont été exécutés séparément. Ils ne constituent pas encore des gates intégrées à ce workflow CI.

## Conclusion

L'exécution analysée s'est terminée avec succès. Les rapports des analyses de sécurité complémentaires sont archivés dans les dossiers correspondants.
