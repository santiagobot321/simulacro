ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_pets FOREIGN KEY (pet_id) REFERENCES pets(id);

ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_veterinarians FOREIGN KEY (veterinarian_id) REFERENCES veterinarians(id);

ALTER TABLE appointments
ADD CONSTRAINT fk_appointments_diagnoses FOREIGN KEY (diagnosis_id) REFERENCES diagnoses(id);
