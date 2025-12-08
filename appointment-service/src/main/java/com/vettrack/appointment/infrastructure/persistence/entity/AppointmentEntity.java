package com.vettrack.appointment.infrastructure.persistence.entity;

import com.vettrack.appointment.domain.model.AppointmentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidad JPA que representa una Cita Médica en la base de datos.
 * Esta clase es un adaptador de la capa de infraestructura para el modelo de dominio 'Appointment'.
 * Contiene anotaciones JPA para el mapeo objeto-relacional y las relaciones con otras entidades.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Entity // Marca la clase como una entidad JPA.
@Table(name = "appointments") // Especifica el nombre de la tabla en la base de datos.
@Data // Genera getters, setters, toString, equals y hashCode.
@NoArgsConstructor // Genera un constructor sin argumentos.
@AllArgsConstructor // Genera un constructor con todos los argumentos.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class AppointmentEntity {
    @Id // Marca el campo como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática de valores para la clave primaria.
    private Long id;

    // Relación Many-to-One con PetEntity.
    // Una cita pertenece a una mascota.
    @ManyToOne
    @JoinColumn(name = "pet_id") // Define la columna de clave foránea en la tabla 'appointments'.
    private PetEntity pet;

    // Relación Many-to-One con VeterinarianEntity.
    // Una cita es asignada a un veterinario.
    @ManyToOne
    @JoinColumn(name = "veterinarian_id") // Define la columna de clave foránea en la tabla 'appointments'.
    private VeterinarianEntity veterinarian;

    private LocalDate date; // Fecha de la cita.
    private LocalTime time; // Hora de la cita.
    private String reason; // Motivo de la cita.

    @Enumerated(EnumType.STRING) // Mapea el enum a su representación String en la base de datos.
    private AppointmentStatus status; // Estado de la cita.

    // Relación One-to-One con DiagnosisEntity.
    // Una cita puede tener un diagnóstico asociado.
    // 'cascade = CascadeType.ALL' significa que las operaciones de persistencia se propagarán.
    // 'JoinColumn' indica que la tabla 'appointments' es la dueña de la relación y contiene la FK.
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "diagnosis_id", referencedColumnName = "id")
    private DiagnosisEntity diagnosis; // Diagnóstico asociado a la cita.
}
