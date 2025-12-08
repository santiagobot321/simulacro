package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase de dominio que representa un Diagnóstico Médico.
 * Esta es una entidad central en el dominio del negocio, libre de dependencias de frameworks.
 * Se asocia a una cita médica y contiene la información del diagnóstico realizado.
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
public class Diagnosis {
    private Long id; // Identificador único del diagnóstico.
    private String description; // Descripción del diagnóstico.
    private String suggestedTreatment; // Tratamiento sugerido.
    private String recommendations; // Recomendaciones adicionales.
}
