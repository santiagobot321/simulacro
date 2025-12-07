package com.vettrack.appointment.infrastructure.rest.dto;

import com.vettrack.appointment.domain.model.AppointmentStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentDto {
    private Long id;
    private Long petId;
    private Long veterinarianId;
    private LocalDate date;
    private LocalTime time;
    private String reason;
    private AppointmentStatus status;
    private DiagnosisDto diagnosis;
}
