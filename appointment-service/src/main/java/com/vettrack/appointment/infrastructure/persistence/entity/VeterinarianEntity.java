package com.vettrack.appointment.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entidad JPA que representa un Veterinario en la base de datos.
 * Esta clase es un adaptador de la capa de infraestructura para el modelo de dominio 'Veterinarian'.
 * Contiene anotaciones JPA para el mapeo objeto-relacional.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Entity // Marca la clase como una entidad JPA.
@Table(name = "veterinarians") // Especifica el nombre de la tabla en la base de datos.
@Data // Genera getters, setters, toString, equals y hashCode.
@NoArgsConstructor // Genera un constructor sin argumentos.
@AllArgsConstructor // Genera un constructor con todos los argumentos.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class VeterinarianEntity {
    @Id // Marca el campo como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática de valores para la clave primaria.
    private Long id;

    private String name; // Nombre del veterinario.

    // Relación One-to-Many con AppointmentEntity.
    // 'mappedBy' indica que la relación es bidireccional y el campo 'veterinarian' en AppointmentEntity es el dueño de la relación.
    @OneToMany(mappedBy = "veterinarian")
    private List<AppointmentEntity> appointments; // Lista de citas asignadas a este veterinario.
}
