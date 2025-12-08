package com.vettrack.appointment.infrastructure.rest.dto;

import com.vettrack.appointment.domain.model.PetSpecies;
import com.vettrack.appointment.domain.model.PetStatus;
import lombok.Data;

/**
 * DTO (Data Transfer Object) para la entidad Pet.
 * Utilizado para la comunicación de datos a través de la API REST.
 * Contiene los campos relevantes de una mascota que se exponen o reciben
 * en las solicitudes y respuestas HTTP.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class PetDto {
    private Long id; // Identificador único de la mascota.
    private String name; // Nombre de la mascota.
    private PetSpecies species; // Especie de la mascota.
    private String breed; // Raza de la mascota.
    private int age; // Edad de la mascota.
    private String ownerName; // Nombre del dueño.
    private String ownerDocument; // Documento del dueño.
    private PetStatus status; // Estado de la mascota.
}
