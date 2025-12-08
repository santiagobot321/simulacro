package com.vettrack.appointment.domain.model;

/**
 * Enumeración que representa los posibles estados de una mascota.
 * Esta es una parte del dominio puro, sin dependencias externas.
 *
 * - ACTIVA: La mascota está activa y puede solicitar citas.
 * - INACTIVA: La mascota está inactiva y no puede solicitar citas.
 */
public enum PetStatus {
    ACTIVA,
    INACTIVA
}
