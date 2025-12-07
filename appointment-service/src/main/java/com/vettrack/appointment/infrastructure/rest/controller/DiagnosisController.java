package com.vettrack.appointment.infrastructure.rest.controller;

import com.vettrack.appointment.application.usecase.DiagnosisUseCase;
import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.infrastructure.rest.dto.AppointmentDto;
import com.vettrack.appointment.infrastructure.rest.dto.DiagnosisDto;
import com.vettrack.appointment.infrastructure.rest.mapper.AppointmentDtoMapper;
import com.vettrack.appointment.infrastructure.rest.mapper.DiagnosisDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments/{appointmentId}/diagnosis")
@RequiredArgsConstructor
public class DiagnosisController {

    private final DiagnosisUseCase diagnosisUseCase;
    private final DiagnosisDtoMapper diagnosisMapper;
    private final AppointmentDtoMapper appointmentMapper;

    @PostMapping
    @PreAuthorize("hasRole('VETERINARIO')")
    public ResponseEntity<AppointmentDto> addDiagnosis(
            @PathVariable Long appointmentId,
            @RequestBody DiagnosisDto diagnosisDto) {
        Diagnosis diagnosis = diagnosisMapper.toDomain(diagnosisDto);
        Appointment appointment = diagnosisUseCase.addDiagnosisToAppointment(appointmentId, diagnosis);
        return ResponseEntity.ok(appointmentMapper.toDto(appointment));
    }
}
