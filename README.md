# VetTrack - Sistema Integral de Gestión Veterinaria

VetTrack es un sistema de gestión para clínicas veterinarias, diseñado para administrar historiales de mascotas, citas médicas y disponibilidad de veterinarios de manera eficiente y escalable. El sistema está construido siguiendo principios de arquitectura de microservicios y arquitectura hexagonal.

## Arquitectura

El sistema se compone de dos microservicios principales:

1.  **`appointment-service`**: El servicio central que gestiona toda la lógica de negocio, incluyendo mascotas, citas, diagnósticos y seguridad. Está construido con **Arquitectura Hexagonal** para separar claramente el dominio del negocio de los detalles de infraestructura.
2.  **`vet-availability-mock-service`**: Un microservicio ligero que simula la disponibilidad de los veterinarios, respondiendo si un veterinario está disponible en una fecha y hora específicas.

### Diagrama de Arquitectura

```
[Cliente (UI/Postman)] -> [appointment-service] <-> [vet-availability-mock-service]
                                |
                                v
                           [PostgreSQL DB]
```

## Tecnologías Utilizadas

-   **Lenguaje**: Java 17
-   **Framework**: Spring Boot 3.2.5
-   **Gestor de Dependencias**: Maven
-   **Base de Datos**: PostgreSQL
-   **Persistencia**: Spring Data JPA / Hibernate
-   **Migraciones de BD**: Flyway
-   **Seguridad**: Spring Security 6, JSON Web Tokens (JWT)
-   **Mapeo de Objetos**: MapStruct
-   **Comunicación entre Microservicios**: Spring Cloud OpenFeign
-   **Contenerización**: Docker y Docker Compose
-   **Pruebas**: JUnit 5, Mockito, Testcontainers
-   **Observabilidad**: Spring Boot Actuator

## Prerrequisitos

Para ejecutar este proyecto, necesitas tener instalado:

-   Java 17 (o superior)
-   Apache Maven 3.8 (o superior)
-   Docker
-   Docker Compose

## Cómo Ejecutar el Proyecto

La forma recomendada de ejecutar el sistema es a través de Docker Compose, ya que levanta todos los servicios y la base de datos de manera coordinada.

1.  **Clona el repositorio:**
    ```sh
    git clone <URL_DEL_REPOSITORIO>
    cd <NOMBRE_DEL_PROYECTO>
    ```

2.  **Levanta los servicios con Docker Compose:**
    Desde la raíz del proyecto, ejecuta el siguiente comando. La primera vez, construirá las imágenes de los microservicios.
    ```sh
    docker-compose up --build
    ```

    Los servicios estarán disponibles en:
    -   **appointment-service**: `http://localhost:8080`
    -   **vet-availability-mock-service**: `http://localhost:8081`
    -   **PostgreSQL Database**: `localhost:5432`

3.  **Para detener los servicios:**
    ```sh
    docker-compose down
    ```

## API Endpoints

A continuación se describen los endpoints principales expuestos por el `appointment-service`.

### Autenticación (`/auth`)

Estos endpoints son públicos y no requieren autenticación.

-   **Registrar un nuevo usuario (dueño):**
    -   `POST /auth/register`
    -   **Body:**
        ```json
        {
            "username": "nombredeusuario",
            "password": "unacontraseña"
        }
        ```

-   **Iniciar sesión y obtener un token JWT:**
    -   `POST /auth/login`
    -   **Body:**
        ```json
        {
            "username": "nombredeusuario",
            "password": "unacontraseña"
        }
        ```
    -   **Respuesta:**
        ```json
        {
            "accessToken": "eyJhbGciOiJIUzUxMiJ9..."
        }
        ```

### Gestión de Mascotas (`/pets`)

Requiere autenticación.

-   **Registrar una nueva mascota:**
    -   `POST /pets`
    -   **Rol requerido**: `ROLE_DUENO` o `ROLE_ADMIN`
    -   **Body:**
        ```json
        {
            "name": "Fido",
            "species": "PERRO",
            "breed": "Labrador",
            "age": 3,
            "ownerName": "Juan Perez",
            "ownerDocument": "123456789",
            "status": "ACTIVA"
        }
        ```

### Gestión de Citas (`/appointments`)

Requiere autenticación.

-   **Solicitar una nueva cita:**
    -   `POST /appointments`
    -   **Rol requerido**: `ROLE_DUENO`
    -   **Body:**
        ```json
        {
            "petId": 1,
            "veterinarianId": 1,
            "date": "2025-12-10",
            "time": "10:00",
            "reason": "Chequeo anual"
        }
        ```
    -   **Respuesta (ejemplo):**
        ```json
        {
            "id": 1,
            "status": "CONFIRMADA",
            ...
        }
        ```

-   **Añadir un diagnóstico a una cita:**
    -   `POST /appointments/{appointmentId}/diagnosis`
    -   **Rol requerido**: `ROLE_VETERINARIO`
    -   **Body:**
        ```json
        {
            "description": "La mascota presenta buen estado de salud general.",
            "suggestedTreatment": "Dieta balanceada y ejercicio regular.",
            "recommendations": "Próximo chequeo en 6 meses."
        }
        ```

## Roles y Autorización

El sistema define tres roles principales:

-   `ROLE_DUENO`: Puede registrar sus mascotas y solicitar citas para ellas.
-   `ROLE_VETERINARIO`: Puede añadir diagnósticos a las citas que le han sido asignadas.
-   `ROLE_ADMIN`: Tiene acceso total al sistema (funcionalidad a expandir).

El control de acceso se implementa con anotaciones `@PreAuthorize` de Spring Security en los endpoints de los controladores.

## Estructura del Proyecto (Arquitectura Hexagonal)

El `appointment-service` sigue una estructura de paquetes basada en la Arquitectura Hexagonal:

-   **`com.vettrack.appointment.domain`**: El núcleo del negocio.
    -   `model`: Contiene las entidades de dominio puras (POJOs) como `Pet`, `Appointment`, etc.
    -   `repository`: Define los **puertos de salida** (interfaces) que el dominio necesita para la persistencia.
    -   `port`: Define otros puertos, como el `VetAvailabilityPort` para servicios externos.
-   **`com.vettrack.appointment.application`**: La capa de aplicación.
    -   `usecase`: Contiene los casos de uso (o servicios de aplicación) que orquestan la lógica de negocio.
-   **`com.vettrack.appointment.infrastructure`**: Los detalles de implementación.
    -   `persistence`: Implementación de los puertos de persistencia con JPA y Spring Data.
        -   `entity`: Entidades JPA.
        -   `jpa`: Repositorios Spring Data JPA.
        -   `adapter`: Adaptadores que implementan las interfaces del `domain.repository`.
    -   `rest`: Implementación de los adaptadores de entrada (controladores) y salida (clientes Feign).
        -   `controller`: Controladores REST que exponen la API.
        -   `client`: Clientes Feign para comunicarse con otros servicios.
    -   `security`: Configuración de Spring Security, filtros JWT y proveedores de tokens.

## Observabilidad

El `appointment-service` expone varios endpoints de Actuator para monitoreo:

-   `GET /actuator/health`: Verifica el estado de salud de la aplicación.
-   `GET /actuator/info`: Muestra información general de la aplicación.
-   `GET /actuator/metrics`: Proporciona métricas detalladas de la aplicación.
-   `GET /actuator/prometheus`: Expone las métricas en un formato compatible con Prometheus.
