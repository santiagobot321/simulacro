package com.vettrack.appointment.infrastructure.rest.client.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO (Data Transfer Object) para la solicitud de disponibilidad de veterinario
 * al microservicio `vet-availability-mock-service`.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class AvailabilityRequest {
    private Long veterinarioId; // ID del veterinario cuya disponibilidad se consulta.
    private LocalDate fecha;     // Fecha para la cual se consulta la disponibilidad.
    private LocalTime hora;      // Hora para la cual se consulta la disponibilidad.
}
