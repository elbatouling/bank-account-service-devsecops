# Vérification de l'attestation de provenance du JAR

## 1. Objectif

L'objectif est de vérifier l'attestation de provenance du fichier JAR avec GitHub CLI.

Deux tests sont réalisés :
- Vérifier le JAR original.
- Modifier une copie du JAR et vérifier que son empreinte ne correspond plus à l'attestation publiée.

## 2. Présentation des outils et concepts

### Sigstore

Sigstore est un projet open source qui permet de signer et de vérifier des artefacts logiciels. Il facilite la confiance dans les fichiers distribués en associant une signature à leur identité et à leur provenance.

Dans notre projet, l'attestation a été signée avec un certificat issu de l'instance publique Sigstore.

### Cosign

Cosign est un outil de l'écosystème Sigstore. Il permet notamment de signer et de vérifier des artefacts logiciels et leurs attestations.

Il contribue à vérifier que les artefacts proviennent d'une source attendue et n'ont pas été modifiés.

### SLSA

SLSA (Supply-chain Levels for Software Artifacts) est un cadre de référence destiné à améliorer la sécurité de la chaîne de production logicielle.

La provenance SLSA contient des informations sur la construction d'un artefact, notamment le dépôt source et le workflow utilisé.

Dans notre projet, l'attestation générée est de type `https://slsa.dev/provenance/v1`.

## 3. Vérification du JAR original

Le fichier original utilisé est :

`bank-account-service-0.0.1-SNAPSHOT.jar`

La vérification est effectuée avec GitHub CLI :

```powershell
gh attestation verify .\verification-attestation\bank-account-service-0.0.1-SNAPSHOT.jar -R elbatouling/bank-account-service-devsecops
```

Résultat obtenu :

```text
Loaded 1 attestation from GitHub API

✓ Verification succeeded!
```

Les informations suivantes ont été vérifiées :
- Dépôt source : `elbatouling/bank-account-service-devsecops`
- Workflow : `.github/workflows/ci.yml@refs/heads/main`
- Type de provenance : `https://slsa.dev/provenance/v1`
- Émetteur OIDC : `https://token.actions.githubusercontent.com`

L'empreinte SHA-256 du JAR original est :

```text
a8c8c611595914f44710e3315870284670bb042f307bae876d35df4a70bcfb77
```

La vérification a réussi.

## 4. Modification du JAR

Une copie du JAR original a été créée afin de conserver le fichier initial.

```powershell
Copy-Item `
  .\verification-attestation\bank-account-service-0.0.1-SNAPSHOT.jar `
  .\verification-attestation\bank-account-service-modified.jar
```

Une modification a ensuite été ajoutée à la copie :

```powershell
Add-Content `
  .\verification-attestation\bank-account-service-modified.jar `
  "MODIFICATION TEST"
```

Les empreintes SHA-256 ont été comparées avec :

```powershell
Get-FileHash .\verification-attestation\bank-account-service-0.0.1-SNAPSHOT.jar -Algorithm SHA256

Get-FileHash .\verification-attestation\bank-account-service-modified.jar -Algorithm SHA256
```

Empreinte du JAR modifié :

```text
6b8221ec7fa10f78b89105143ddd64746a628f86a0dc8bff5a3aa729a0c7b8dd
```

Les deux empreintes sont différentes.

## 5. Vérification du JAR modifié

La commande suivante a été exécutée :

```powershell
gh attestation verify .\verification-attestation\bank-account-service-modified.jar -R elbatouling/bank-account-service-devsecops
```

Résultat obtenu :

```text
✗ Loading attestations from GitHub API failed

Error: HTTP 404: Not Found
```

GitHub ne trouve aucune attestation correspondant à la nouvelle empreinte SHA-256 du fichier modifié.

Ce résultat est attendu, car l'attestation a été créée pour le JAR original et non pour sa copie modifiée.

## 6. Conclusion

Les deux tests montrent l'intérêt des attestations de provenance.

Le JAR original possède une attestation valide qui permet de vérifier son origine et les informations de son processus de construction.

Après modification du fichier, son empreinte SHA-256 change et GitHub ne retrouve plus d'attestation correspondant à cette nouvelle empreinte.

Cette manipulation permet de montrer l'intérêt de Sigstore, de la provenance SLSA et de la vérification des artefacts dans une chaîne DevSecOps.

## 7. Captures d'écran

Les captures suivantes illustrent les tests réalisés :

- `16-verification-jar-original.png` : vérification réussie du JAR original.
- `17-empreintes-jar-original-et-modifie.png` : comparaison des empreintes SHA-256.
- `18-verification-jar-modifie.png` : absence d'attestation pour le JAR modifié.

## 8. Vérification par le binôme

La vérification doit également être refaite par Elbatoul, conformément à la demande du ticket KAN-32.