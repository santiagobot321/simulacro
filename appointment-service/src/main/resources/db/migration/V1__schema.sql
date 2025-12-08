-- V1__schema.sql
-- Este script de migración de Flyway crea las tablas iniciales de la base de datos
-- para el microservicio de gestión de citas.
-- Flyway ejecuta este script una vez, al inicio de la aplicación, si la base de datos
-- está vacía o si esta versión de esquema aún no ha sido aplicada.

-- Tabla para almacenar información de las mascotas.
CREATE TABLE pets (
    id BIGSERIAL PRIMARY KEY, -- Identificador único de la mascota, autoincremental.
    name VARCHAR(255) NOT NULL, -- Nombre de la mascota, obligatorio.
    species VARCHAR(255) NOT NULL, -- Especie de la mascota (ej. PERRO, GATO), obligatorio.
    breed VARCHAR(255), -- Raza de la mascota, opcional.
    age INT NOT NULL, -- Edad de la mascota, obligatorio.
    owner_name VARCHAR(255), -- Nombre del dueño, opcional.
    owner_document VARCHAR(255) NOT NULL, -- Documento de identificación del dueño, obligatorio.
    status VARCHAR(255) NOT NULL -- Estado de la mascota (ej. ACTIVA, INACTIVA), obligatorio.
);

-- Tabla para almacenar información de los veterinarios.
CREATE TABLE veterinarians (
    id BIGSERIAL PRIMARY KEY, -- Identificador único del veterinario, autoincremental.
    name VARCHAR(255) NOT NULL -- Nombre del veterinario, obligatorio.
);

-- Tabla para almacenar información de los diagnósticos.
CREATE TABLE diagnoses (
    id BIGSERIAL PRIMARY KEY, -- Identificador único del diagnóstico, autoincremental.
    description TEXT, -- Descripción detallada del diagnóstico, opcional.
    suggested_treatment TEXT, -- Tratamiento sugerido, opcional.
    recommendations TEXT -- Recomendaciones adicionales, opcional.
);

-- Tabla para almacenar información de las citas médicas.
CREATE TABLE appointments (
    id BIGSERIAL PRIMARY KEY, -- Identificador único de la cita, autoincremental.
    pet_id BIGINT NOT NULL, -- Clave foránea a la tabla 'pets', obligatorio.
    veterinarian_id BIGINT NOT NULL, -- Clave foránea a la tabla 'veterinarians', obligatorio.
    date DATE NOT NULL, -- Fecha de la cita, obligatorio.
    time TIME NOT NULL, -- Hora de la cita, obligatorio.
    reason VARCHAR(255), -- Motivo de la cita, opcional.
    status VARCHAR(255) NOT NULL, -- Estado de la cita (ej. PENDIENTE, CONFIRMADA), obligatorio.
    diagnosis_id BIGINT -- Clave foránea a la tabla 'diagnoses', opcional (puede ser nulo).
);

-- Tabla para almacenar información de los usuarios del sistema.
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY, -- Identificador único del usuario, autoincremental.
    username VARCHAR(255) NOT NULL UNIQUE, -- Nombre de usuario, obligatorio y único.
    password VARCHAR(255) NOT NULL -- Contraseña del usuario (encriptada), obligatorio.
);

-- Tabla de unión para almacenar los roles de los usuarios (relación muchos a muchos implícita).
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL, -- Clave foránea a la tabla 'users', obligatorio.
    role VARCHAR(255) NOT NULL, -- Rol asignado al usuario (ej. 'ROLE_DUENO'), obligatorio.
    -- Define la clave foránea que referencia la tabla 'users'.
    CONSTRAINT fk_user_roles_users FOREIGN KEY (user_id) REFERENCES users(id)
);
