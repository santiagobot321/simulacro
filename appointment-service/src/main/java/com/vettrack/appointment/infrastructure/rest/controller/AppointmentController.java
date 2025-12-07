package com.vettrack.appointment.infrastructure.rest.controller;

import com.vettrack.appointment.application.usecase.AppointmentUseCase;
import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.infrastructure.rest.dto.AppointmentDto;
import com.vettrack.appointment.infrastructure.rest.mapper.AppointmentDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentUseCase appointmentUseCase;
    private final AppointmentDtoMapper mapper;

    @PostMapping
    @PreAuthorize("hasRole('DUENO')")
    public ResponseEntity<AppointmentDto> requestAppointment(@RequestBody AppointmentDto appointmentDto) {
        Appointment appointment = mapper.toDomain(appointmentDto);
        Appointment requestedAppointment = appointmentUseCase.requestAppointment(appointment);
        return ResponseEntity.ok(mapper.toDto(requestedAppointment));
    }
}
