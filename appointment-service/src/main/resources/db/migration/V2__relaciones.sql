-- V2__relaciones.sql
-- Este script de migración de Flyway añade las restricciones de clave foránea
-- a la tabla 'appointments', estableciendo las relaciones entre las entidades.
-- Flyway ejecuta este script después de V1__schema.sql.

-- Añade una restricción de clave foránea a la tabla 'appointments'.
-- Establece una relación entre 'appointments.pet_id' y 'pets.id'.
-- Esto asegura que cada cita esté asociada a una mascota existente.
ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_pets FOREIGN KEY (pet_id) REFERENCES pets(id);

-- Añade una restricción de clave foránea a la tabla 'appointments'.
-- Establece una relación entre 'appointments.veterinarian_id' y 'veterinarians.id'.
-- Esto asegura que cada cita esté asignada a un veterinario existente.
ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_veterinarians FOREIGN KEY (veterinarian_id) REFERENCES veterinarians(id);

-- Añade una restricción de clave foránea a la tabla 'appointments'.
-- Establece una relación entre 'appointments.diagnosis_id' y 'diagnoses.id'.
-- Esto asegura que si una cita tiene un diagnóstico, este diagnóstico exista.
-- La columna 'diagnosis_id' puede ser NULL, lo que permite que las citas no tengan un diagnóstico.
ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_diagnoses FOREIGN KEY (diagnosis_id) REFERENCES diagnoses(id);
