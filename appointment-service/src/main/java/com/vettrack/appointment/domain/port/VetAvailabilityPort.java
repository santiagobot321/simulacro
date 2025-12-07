package com.vettrack.appointment.domain.port;

import java.time.LocalDate;
import java.time.LocalTime;

public interface VetAvailabilityPort {
    boolean isVetAvailable(Long vetId, LocalDate date, LocalTime time);
}
