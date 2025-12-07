package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.domain.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PetUseCase {

    private final PetRepository petRepository;

    @Transactional
    public Pet registerPet(Pet pet) {
        if (pet.getOwnerDocument() == null || pet.getOwnerDocument().isBlank()) {
            throw new IllegalArgumentException("Owner document is required");
        }
        if (pet.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        return petRepository.save(pet);
    }
}
