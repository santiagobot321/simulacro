package com.vettrack.appointment.domain.model;

public enum AppointmentStatus {
    PENDIENTE,
    CONFIRMADA,
    CANCELADA,
    RECHAZADA // Added for the case where the vet is not available
}
