
# Image Java 17 légère
FROM eclipse-temurin:17-jre

# Répertoire de travail
WORKDIR /app

# Copier le JAR généré par Maven
COPY target/bank-account-service-0.0.1-SNAPSHOT.jar app.jar

# Exécuter avec un utilisateur non privilégié
USER 10001

# Port de l'application
EXPOSE 8082

# Activer le profil production
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "app.jar"]
