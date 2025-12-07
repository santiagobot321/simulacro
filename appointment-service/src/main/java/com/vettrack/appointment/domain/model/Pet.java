package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pet {
    private Long id;
    private String name;
    private PetSpecies species;
    private String breed;
    private int age;
    private String ownerName;
    private String ownerDocument;
    private PetStatus status;
}
