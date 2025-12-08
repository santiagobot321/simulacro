package com.vettrack.appointment.domain.model;

/**
 * Enumeración que representa los posibles estados de una cita médica.
 * Esta es una parte del dominio puro, sin dependencias externas.
 *
 * - PENDIENTE: La cita ha sido solicitada pero aún no confirmada.
 * - CONFIRMADA: La cita ha sido confirmada y el veterinario está disponible.
 * - CANCELADA: La cita ha sido cancelada por el dueño o la clínica.
 * - RECHAZADA: La cita fue rechazada automáticamente (ej. por falta de disponibilidad del veterinario).
 */
public enum AppointmentStatus {
    PENDIENTE,
    CONFIRMADA,
    CANCELADA,
    RECHAZADA
}
