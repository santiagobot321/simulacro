package com.vettrack.appointment.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa un Diagnóstico en la base de datos.
 * Esta clase es un adaptador de la capa de infraestructura para el modelo de dominio 'Diagnosis'.
 * Contiene anotaciones JPA para el mapeo objeto-relacional.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Entity // Marca la clase como una entidad JPA.
@Table(name = "diagnoses") // Especifica el nombre de la tabla en la base de datos.
@Data // Genera getters, setters, toString, equals y hashCode.
@NoArgsConstructor // Genera un constructor sin argumentos.
@AllArgsConstructor // Genera un constructor con todos los argumentos.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class DiagnosisEntity {
    @Id // Marca el campo como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática de valores para la clave primaria.
    private Long id;

    private String description; // Descripción del diagnóstico.
    private String suggestedTreatment; // Tratamiento sugerido.
    private String recommendations; // Recomendaciones adicionales.

    // Relación One-to-One con AppointmentEntity.
    // 'mappedBy' indica que la relación es bidireccional y el campo 'diagnosis' en AppointmentEntity es el dueño de la relación.
    @OneToOne(mappedBy = "diagnosis")
    private AppointmentEntity appointment; // Cita asociada a este diagnóstico.
}
