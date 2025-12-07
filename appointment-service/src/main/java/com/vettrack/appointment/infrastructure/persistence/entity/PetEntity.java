package com.vettrack.appointment.infrastructure.persistence.entity;

import com.vettrack.appointment.domain.model.PetSpecies;
import com.vettrack.appointment.domain.model.PetStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "pets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private PetSpecies species;
    private String breed;
    private int age;
    private String ownerName;
    private String ownerDocument;
    @Enumerated(EnumType.STRING)
    private PetStatus status;

    @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointments;
}
