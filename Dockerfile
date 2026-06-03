# --- Étape 1 : Compilation du projet ---
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copier le fichier de configuration Maven
COPY pom.xml .

# Télécharger les dépendances pour les mettre en cache Docker (optimisation du temps de build)
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Compiler et générer le fichier JAR en ignorant les tests pour aller plus vite
RUN mvn clean package -DskipTests

# --- Étape 2 : Création de l'image d'exécution légère ---
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copier uniquement le fichier JAR généré à l'étape précédente
COPY --from=build /app/target/produits-0.0.1-SNAPSHOT.jar app.jar

# Informer Docker que l'application écoute sur le port 8081
EXPOSE 8081

# Commande pour démarrer le microservice
ENTRYPOINT ["java", "-jar", "app.jar"]