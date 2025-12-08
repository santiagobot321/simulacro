# Multi-stage Dockerfile for VetTrack System

# --- Build Stage (maven:3.8.4-openjdk-17) ---
# Esta etapa se encarga de compilar todo el proyecto Maven multi-módulo.
# Utiliza una imagen de Maven con OpenJDK 17.
FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app

# Copia el POM padre y luego los directorios de cada módulo.
# Esto es crucial para proyectos multi-módulo, ya que Maven necesita acceso
# a todos los POMs para resolver las dependencias y la estructura del proyecto.
COPY pom.xml .
COPY appointment-service/ appointment-service/
COPY vet-availability-mock-service/ vet-availability-mock-service/

# Ejecuta el comando Maven para limpiar y construir todos los módulos.
# '-DskipTests' se usa para saltar las pruebas durante la construcción de la imagen Docker,
# lo que acelera el proceso. Las pruebas se ejecutarían por separado en CI/CD.
RUN mvn clean install -DskipTests

# --- Appointment Service Run Stage (eclipse-temurin:17-jre-focal) ---
# Esta etapa crea la imagen final para el microservicio 'appointment-service'.
# Utiliza una imagen JRE (Java Runtime Environment) ligera para reducir el tamaño de la imagen final.
FROM eclipse-temurin:17-jre-focal AS appointment-service-run
WORKDIR /app

# Copia el JAR ejecutable del 'appointment-service' desde la etapa de construcción ('build').
# El JAR se encuentra en el directorio 'target' del módulo correspondiente.
COPY --from=build /app/appointment-service/target/*.jar app.jar

# Expone el puerto en el que el servicio escuchará las conexiones.
EXPOSE 8080

# Define el comando que se ejecutará cuando se inicie el contenedor.
# Inicia la aplicación Spring Boot.
ENTRYPOINT ["java","-jar","app.jar"]

# --- Vet Availability Mock Service Run Stage (eclipse-temurin:17-jre-focal) ---
# Esta etapa crea la imagen final para el microservicio 'vet-availability-mock-service'.
# También utiliza una imagen JRE ligera.
FROM eclipse-temurin:17-jre-focal AS vet-availability-mock-service-run
WORKDIR /app

# Copia el JAR ejecutable del 'vet-availability-mock-service' desde la etapa de construcción ('build').
COPY --from=build /app/vet-availability-mock-service/target/*.jar app.jar

# Expone el puerto en el que el servicio escuchará las conexiones.
EXPOSE 8081

# Define el comando que se ejecutará cuando se inicie el contenedor.
# Inicia la aplicación Spring Boot.
ENTRYPOINT ["java","-jar","app.jar"]
