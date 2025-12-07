# Multi-stage Dockerfile for VetTrack System

# --- Build Stage ---
FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app

# Copy the parent POM and then the module directories
COPY pom.xml .
COPY appointment-service/ appointment-service/
COPY vet-availability-mock-service/ vet-availability-mock-service/

# Build all modules
RUN mvn clean install -DskipTests

# --- Appointment Service Run Stage ---
FROM eclipse-temurin:17-jre-focal AS appointment-service-run
WORKDIR /app
COPY --from=build /app/appointment-service/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]

# --- Vet Availability Mock Service Run Stage ---
FROM eclipse-temurin:17-jre-focal AS vet-availability-mock-service-run
WORKDIR /app
COPY --from=build /app/vet-availability-mock-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","app.jar"]
