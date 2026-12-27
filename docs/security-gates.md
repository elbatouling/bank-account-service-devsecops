# Security Gates (KAN-33)

## 1. Politique
La provenance du JAR n'est générée que sur `main` et seulement si tous les jobs précédents réussissent
(`needs: [build, sast, secrets, sca, image]`).

| Gate | Outil | Condition de blocage | Preuve du blocage |
|---|---|---|---|
| G1 SAST | Semgrep (`p/java` + règle `sql-concatenation`) | Au moins un résultat | Démontré : run #9 rouge, puis correction par requête paramétrée |
| G2 Secrets | Gitleaks 8.30.1, historique Git | Au moins un secret détecté | Démontré : run #15 rouge, vert après suppression de la branche de test (run #7 relancé) |
| G3 Dépendances | Trivy 0.69.3 (fs) | CRITICAL ou HIGH avec correctif disponible | Configuré ; blocage non démontré dans le pipeline |
| G4 Image | Trivy (image Docker) | CRITICAL ou HIGH avec correctif disponible | Configuré ; blocage non démontré dans le pipeline |
| G5 Build et tests | Maven | Compilation ou test en échec | Configuré |

## 2. Effet sur la fusion
`main` exige la revue d'une autre personne que le dernier auteur du push.
A vérifier : les jobs ci-dessus sont-ils déclarés comme checks obligatoires dans la protection de `main` ?
Sans cela, une Pull Request avec un job rouge peut encore être fusionnée.

## 3. Exceptions
Toute exception (contournement de la protection, vulnérabilité acceptée) est notée avec son auteur, sa date,
sa justification et une date de réexamen.

## 4. Limites
- MEDIUM, LOW et les vulnérabilités sans correctif ne bloquent pas.
- L'attestation couvre le JAR, pas l'image Docker.
- Semgrep et l'image Gitleaks ne sont pas épinglés par empreinte.
