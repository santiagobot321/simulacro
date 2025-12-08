package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase de dominio que representa un Veterinario.
 * Esta es una entidad central en el dominio del negocio, libre de dependencias de frameworks.
 * Contiene la información esencial de un veterinario.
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
public class Veterinarian {
    private Long id; // Identificador único del veterinario.
    private String name; // Nombre del veterinario.
    // Otros detalles del veterinario (especialidad, contacto, etc.) podrían añadirse aquí.
}
