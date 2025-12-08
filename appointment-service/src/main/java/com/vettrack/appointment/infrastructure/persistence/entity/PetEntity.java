package com.vettrack.appointment.infrastructure.persistence.entity;

import com.vettrack.appointment.domain.model.PetSpecies;
import com.vettrack.appointment.domain.model.PetStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entidad JPA que representa una Mascota en la base de datos.
 * Esta clase es un adaptador de la capa de infraestructura para el modelo de dominio 'Pet'.
 * Contiene anotaciones JPA para el mapeo objeto-relacional.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Entity // Marca la clase como una entidad JPA.
@Table(name = "pets") // Especifica el nombre de la tabla en la base de datos.
@Data // Genera getters, setters, toString, equals y hashCode.
@NoArgsConstructor // Genera un constructor sin argumentos.
@AllArgsConstructor // Genera un constructor con todos los argumentos.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class PetEntity {
    @Id // Marca el campo como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática de valores para la clave primaria.
    private Long id;

    private String name; // Nombre de la mascota.

    @Enumerated(EnumType.STRING) // Mapea el enum a su representación String en la base de datos.
    private PetSpecies species; // Especie de la mascota.

    private String breed; // Raza de la mascota.
    private int age; // Edad de la mascota.
    private String ownerName; // Nombre del dueño.
    private String ownerDocument; // Documento del dueño.

    @Enumerated(EnumType.STRING) // Mapea el enum a su representación String en la base de datos.
    private PetStatus status; // Estado de la mascota.

    // Relación One-to-Many con AppointmentEntity.
    // 'mappedBy' indica que la relación es bidireccional y el campo 'pet' en AppointmentEntity es el dueño de la relación.
    // 'cascade = CascadeType.ALL' significa que las operaciones de persistencia (guardar, eliminar)
    // se propagarán desde PetEntity a las AppointmentEntity asociadas.
    @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointments; // Lista de citas asociadas a esta mascota.
}
