package com.vettrack.appointment.infrastructure.rest.client.dto;

import lombok.Data;

@Data
public class AvailabilityResponse {
    private Long veterinarioId;
    private boolean disponible;
    private String motivo;
}
