package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

/**
 * DTO (Data Transfer Object) para la entidad Diagnosis.
 * Utilizado para la comunicación de datos a través de la API REST.
 * Contiene los campos relevantes de un diagnóstico que se exponen o reciben
 * en las solicitudes y respuestas HTTP.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class DiagnosisDto {
    private Long id; // Identificador único del diagnóstico.
    private String description; // Descripción del diagnóstico.
    private String suggestedTreatment; // Tratamiento sugerido.
    private String recommendations; // Recomendaciones adicionales.
}
