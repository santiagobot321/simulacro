package com.vettrack.appointment.infrastructure.rest.dto;

import com.vettrack.appointment.domain.model.PetSpecies;
import com.vettrack.appointment.domain.model.PetStatus;
import lombok.Data;

@Data
public class PetDto {
    private Long id;
    private String name;
    private PetSpecies species;
    private String breed;
    private int age;
    private String ownerName;
    private String ownerDocument;
    private PetStatus status;
}
