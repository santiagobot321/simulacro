package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase de dominio que representa una Mascota.
 * Esta es una entidad central en el dominio del negocio, libre de dependencias de frameworks
 * y representa el estado y comportamiento de una mascota.
 *
 * Utiliza Lombok para reducir el boilerplate code:
 * - @Data: Genera getters, setters, toString, equals y hashCode.
 * - @NoArgsConstructor: Genera un constructor sin argumentos.
 * - @AllArgsConstructor: Genera un constructor con todos los argumentos.
 * - @Builder: Proporciona un patrón de construcción para crear instancias de la clase.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pet {
    private Long id; // Identificador único de la mascota.
    private String name; // Nombre de la mascota.
    private PetSpecies species; // Especie de la mascota (ej. PERRO, GATO).
    private String breed; // Raza de la mascota.
    private int age; // Edad de la mascota.
    private String ownerName; // Nombre del dueño de la mascota.
    private String ownerDocument; // Documento de identificación del dueño de la mascota.
    private PetStatus status; // Estado de la mascota (ej. ACTIVA, INACTIVA).
}
