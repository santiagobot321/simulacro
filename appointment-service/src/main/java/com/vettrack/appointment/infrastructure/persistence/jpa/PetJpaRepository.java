package com.vettrack.appointment.infrastructure.persistence.jpa;

import com.vettrack.appointment.infrastructure.persistence.entity.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetJpaRepository extends JpaRepository<PetEntity, Long> {
}
