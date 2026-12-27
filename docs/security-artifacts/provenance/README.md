# Preuve de provenance du JAR

## Artefact vérifié

- Fichier : bank-account-service-0.0.1-SNAPSHOT.jar
- Exécution GitHub Actions : 52013731686
- Branche : main
- Workflow : .github/workflows/ci.yml
- Taille : 71 670 998 octets

## Empreinte SHA-256

`a8c8c611595914f44710e3315870284670bb042f307bae876d35df4a70bcfb77`

## Vérification

La vérification a été effectuée avec GitHub CLI :

`gh attestation verify`

Résultat obtenu précédemment : Verification succeeded!

Le JAR modifié lors du test KAN-32 ne possède pas d'attestation correspondant à sa nouvelle empreinte.

## Attestation GitHub

https://github.com/elbatouling/bank-account-service-devsecops/attestations/87232208

## Conservation

Le JAR original est disponible dans les artefacts GitHub Actions.
Le fichier binaire n'est pas conservé dans le dépôt Git afin d'éviter d'y ajouter un fichier volumineux.
