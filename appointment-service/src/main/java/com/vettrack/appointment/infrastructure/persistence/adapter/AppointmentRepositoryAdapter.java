package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.AppointmentJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.AppointmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AppointmentRepositoryAdapter implements AppointmentRepository {

    private final AppointmentJpaRepository jpaRepository;
    private final AppointmentMapper mapper;

    @Override
    public Appointment save(Appointment appointment) {
        var entity = mapper.toEntity(appointment);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }
}
