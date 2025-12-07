package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Appointment;

import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);
    Optional<Appointment> findById(Long id);
}
