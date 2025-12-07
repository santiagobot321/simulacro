package com.vettrack.appointment.infrastructure.rest.client.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class AvailabilityRequest {
    private Long veterinarioId;
    private LocalDate fecha;
    private LocalTime hora;
}
