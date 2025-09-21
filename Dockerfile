# Stage 1: Build the application
FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Explicitly copy your specific JAR file
COPY --from=builder /app/target/skillswap-backend-0.0.1-SNAPSHOT.jar skillswap.jar

EXPOSE 8080

# Environment variables will be passed from docker-compose or Render
ENTRYPOINT ["java", "-jar", "skillswap.jar"]