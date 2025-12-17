# ================================
# Stage 1: Build with Maven
# ================================
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .

COPY Backend/pom.xml ./Backend/
COPY Backend/rest-api/pom.xml ./Backend/rest-api/
COPY Backend/server/pom.xml ./Backend/server/

# Download dependencies
WORKDIR /app/Backend
RUN mvn dependency:go-offline -B

# Copy source code
COPY Backend/rest-api/src ./rest-api/src
COPY Backend/server/src ./server/src

# Build the application
RUN mvn clean package -DskipTests -B

# ================================
# Stage 2: Runtime with JRE
# ================================
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# Create non-root user
RUN groupadd -r spring && useradd -r -g spring spring

# Copy built JAR
COPY --from=builder /app/Backend/server/target/*.jar app.jar

# Change ownership
RUN chown -R spring:spring /app

USER spring

# Expose port
EXPOSE 8080

# JVM options
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

# Run application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
