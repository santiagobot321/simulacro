package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Appointment;

import java.util.Optional;

/**
 * Interfaz de repositorio (puerto de salida) para la entidad Appointment.
 * Define las operaciones que el dominio necesita para interactuar con la persistencia
 * de objetos Appointment, sin especificar cómo se implementan esas operaciones.
 * Esto es clave en la Arquitectura Hexagonal: el dominio define qué necesita,
 * y la infraestructura (adaptadores) se encarga del cómo.
 */
public interface AppointmentRepository {
    /**
     * Guarda una cita en el sistema de persistencia.
     * Si la cita ya existe (tiene ID), la actualiza; de lo contrario, la crea.
     * @param appointment La cita a guardar.
     * @return La cita guardada, posiblemente con un ID generado.
     */
    Appointment save(Appointment appointment);

    /**
     * Busca una cita por su identificador único.
     * @param id El ID de la cita a buscar.
     * @return Un Optional que contiene la cita si se encuentra, o vacío si no.
     */
    Optional<Appointment> findById(Long id);
}
