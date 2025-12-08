package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Clase de dominio que representa una Cita Médica.
 * Esta es una entidad central en el dominio del negocio, libre de dependencias de frameworks.
 * Contiene la información esencial de una cita, incluyendo referencias a la mascota, veterinario y diagnóstico.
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
public class Appointment {
    private Long id; // Identificador único de la cita.
    private Pet pet; // La mascota asociada a esta cita. (Relación de agregación/composición)
    private Veterinarian veterinarian; // El veterinario asignado a esta cita. (Relación de agregación/composición)
    private LocalDate date; // Fecha de la cita.
    private LocalTime time; // Hora de la cita.
    private String reason; // Motivo de la cita.
    private AppointmentStatus status; // Estado actual de la cita (PENDIENTE, CONFIRMADA, CANCELADA, RECHAZADA).
    private Diagnosis diagnosis; // Diagnóstico asociado a la cita (opcional, relación 1-1).
}
