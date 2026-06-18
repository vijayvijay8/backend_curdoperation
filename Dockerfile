# --- STAGE 1: Build the package ---
# Switched to Temurin Java 21
FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app

# Cache dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy code and build executable JAR
COPY src ./src
RUN mvn clean package -DskipTests

# --- STAGE 2: Lightweight Runtime ---
# Switched to Runtime Java 21
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]