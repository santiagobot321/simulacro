package com.vettrack.appointment.infrastructure.rest.client.dto;

import lombok.Data;

/**
 * DTO (Data Transfer Object) para la respuesta de disponibilidad de veterinario
 * desde el microservicio `vet-availability-mock-service`.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class AvailabilityResponse {
    private Long veterinarioId; // ID del veterinario consultado.
    private boolean disponible;  // Indica si el veterinario está disponible.
    private String motivo;       // Motivo de la disponibilidad o no disponibilidad.
}
