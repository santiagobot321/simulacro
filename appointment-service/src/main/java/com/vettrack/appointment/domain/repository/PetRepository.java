package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Pet;

import java.util.Optional;

public interface PetRepository {
    Pet save(Pet pet);
    Optional<Pet> findById(Long id);
}
