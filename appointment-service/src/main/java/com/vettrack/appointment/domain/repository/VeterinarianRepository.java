package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Veterinarian;

import java.util.Optional;

public interface VeterinarianRepository {
    Optional<Veterinarian> findById(Long id);
}
