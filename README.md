# Bank Account Service – DevSecOps

## 1. Présentation

Ce projet consiste à développer et sécuriser un microservice de gestion des comptes bancaires avec une démarche DevSecOps.

L'application repose sur Spring Boot et expose des API REST et GraphQL.

## 2. Technologies utilisées

- Java 17
- Spring Boot
- Maven
- Spring Data JPA
- H2 Database
- Docker

## 3. Fonctionnalités

- Consulter la liste des comptes bancaires.
- Consulter un compte par son identifiant.
- Créer un compte bancaire.
- Modifier un compte bancaire.
- Supprimer un compte bancaire.
- Valider les données reçues par l'API REST.

## 4. API GraphQL

Le schéma GraphQL est défini dans le fichier `src/main/resources/graphql/schema.graphqls`.

L'application expose les endpoints suivants en environnement de développement :

- **GraphQL :** `http://localhost:8082/graphql`
- **GraphiQL :** `http://localhost:8082/graphiql`

Les opérations disponibles sont :

**Queries :**
- `accountsList` : consulter la liste des comptes.
- `bankAccountById` : consulter un compte par son identifiant.

**Mutations :**
- `addAccount` : créer un compte.
- `updateAccount` : modifier un compte.
- `deleteAccount` : supprimer un compte.

Les requêtes et mutations ont été testées depuis l'interface GraphiQL.

## 5. Construction avec Maven

Sous Windows :

```powershell
.\mvnw.cmd clean package
```

## 6. Construction de l'image Docker

```powershell
docker build -t bank-account-service:devsecops-v2 .
```

Le Dockerfile utilise deux étapes : une étape de compilation Maven et une étape d'exécution avec Java 17.

## 7. Exécution du conteneur

```powershell
docker run -d --name bank-account-devsecops-v2 -p 8086:8082 bank-account-service:devsecops-v2
```

L'application est accessible sur :

`http://localhost:8086`

API REST :

`http://localhost:8086/api/bankAccounts`

## 8. Vérification

```powershell
docker ps
docker logs bank-account-devsecops-v2
```

## 9. Profil de production

Le conteneur utilise le profil Spring `prod`.

Les paramètres de connexion à la base de données peuvent être configurés avec les variables d'environnement `DB_URL`, `DB_USERNAME` et `DB_PASSWORD`.

La console H2 et GraphiQL sont désactivés dans ce profil.
