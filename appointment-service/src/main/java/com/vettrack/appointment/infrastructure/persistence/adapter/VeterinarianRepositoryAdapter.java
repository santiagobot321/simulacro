package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Veterinarian;
import com.vettrack.appointment.domain.repository.VeterinarianRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.VeterinarianJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.VeterinarianMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VeterinarianRepositoryAdapter implements VeterinarianRepository {

    private final VeterinarianJpaRepository jpaRepository;
    private final VeterinarianMapper mapper;

    @Override
    public Optional<Veterinarian> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }
}
