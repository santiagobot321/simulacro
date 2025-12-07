package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diagnosis {
    private Long id;
    private String description;
    private String suggestedTreatment;
    private String recommendations;
}
