# Étape 1 : construction de l'application
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /workspace

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package

# Étape 2 : image d'exécution
FROM eclipse-temurin:17-jre-noble

# Mise à jour des paquets système pour corriger les vulnérabilités
USER root
RUN apt-get update \
    && apt-get upgrade -y \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY --from=build /workspace/target/bank-account-service-0.0.1-SNAPSHOT.jar app.jar

# Utilisateur non privilégié
USER 10001:10001

EXPOSE 8082

ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "app.jar"]
