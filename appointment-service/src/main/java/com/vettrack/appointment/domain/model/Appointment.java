package com.vettrack.appointment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {
    private Long id;
    private Pet pet;
    private Veterinarian veterinarian;
    private LocalDate date;
    private LocalTime time;
    private String reason;
    private AppointmentStatus status;
    private Diagnosis diagnosis;
}
