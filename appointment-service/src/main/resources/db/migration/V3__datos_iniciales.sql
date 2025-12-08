-- V3__datos_iniciales.sql
-- Este script de migración de Flyway inserta datos iniciales en la base de datos.
-- Flyway ejecuta este script después de V2__relaciones.sql.

-- Inserta dos registros de veterinarios en la tabla 'veterinarians'.
-- Estos veterinarios estarán disponibles en el sistema desde el inicio.
INSERT INTO veterinarians (name) VALUES ('Dr. Smith');
INSERT INTO veterinarians (name) VALUES ('Dr. Jones');
