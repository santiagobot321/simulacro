package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.domain.repository.PetRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.PetJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.PetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PetRepositoryAdapter implements PetRepository {

    private final PetJpaRepository jpaRepository;
    private final PetMapper mapper;

    @Override
    public Pet save(Pet pet) {
        var entity = mapper.toEntity(pet);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Pet> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }
}
