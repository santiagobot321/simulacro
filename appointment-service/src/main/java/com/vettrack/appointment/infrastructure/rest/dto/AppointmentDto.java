package com.vettrack.appointment.infrastructure.rest.dto;

import com.vettrack.appointment.domain.model.AppointmentStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO (Data Transfer Object) para la entidad Appointment.
 * Utilizado para la comunicación de datos a través de la API REST.
 * Contiene los campos relevantes de una cita que se exponen o reciben
 * en las solicitudes y respuestas HTTP.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class AppointmentDto {
    private Long id; // Identificador único de la cita.
    private Long petId; // ID de la mascota asociada a la cita.
    private Long veterinarianId; // ID del veterinario asignado a la cita.
    private LocalDate date; // Fecha de la cita.
    private LocalTime time; // Hora de la cita.
    private String reason; // Motivo de la cita.
    private AppointmentStatus status; // Estado de la cita.
    private DiagnosisDto diagnosis; // Diagnóstico asociado a la cita (puede ser nulo).
}
