FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

# Copier le POM racine (PI-GROMED)
COPY pom.xml .

# Copier le module Backend complet
COPY Backend/ Backend/

# Builder depuis Backend
WORKDIR /app/Backend
RUN mvn clean package -DskipTests -pl server -am

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=builder /app/Backend/server/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
