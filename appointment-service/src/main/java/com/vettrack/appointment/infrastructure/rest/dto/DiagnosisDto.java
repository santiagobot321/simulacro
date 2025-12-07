package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

@Data
public class DiagnosisDto {
    private Long id;
    private String description;
    private String suggestedTreatment;
    private String recommendations;
}
