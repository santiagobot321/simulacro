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

/**
 * Controlador REST para la gestión de diagnósticos.
 * Expone endpoints HTTP para interactuar con las funcionalidades relacionadas con la adición
 * de diagnósticos a las citas.
 * Actúa como un adaptador de entrada (driving adapter) en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@RestController // Marca la clase como un controlador REST.
@RequestMapping("/appointments/{appointmentId}/diagnosis") // Define la ruta base para los endpoints de diagnóstico,
                                                          // incluyendo un path variable para el ID de la cita.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class DiagnosisController {

    // Inyección del caso de uso de diagnóstico para delegar la lógica de negocio.
    private final DiagnosisUseCase diagnosisUseCase;
    // Inyección del mapper para convertir entre DTOs de diagnóstico y modelos de dominio.
    private final DiagnosisDtoMapper diagnosisMapper;
    // Inyección del mapper para convertir entre DTOs de cita y modelos de dominio.
    private final AppointmentDtoMapper appointmentMapper;

    /**
     * Endpoint para añadir un diagnóstico a una cita específica.
     * Accesible solo para usuarios con el rol 'VETERINARIO'.
     *
     * @param appointmentId El ID de la cita a la que se le añadirá el diagnóstico.
     * @param diagnosisDto El DTO del diagnóstico a añadir, recibido en el cuerpo de la solicitud.
     * @return ResponseEntity con el DTO de la cita actualizada (con el diagnóstico) y un estado HTTP 200 OK.
     */
    @PostMapping // Mapea las solicitudes POST a la ruta.
    @PreAuthorize("hasRole('VETERINARIO')") // Restringe el acceso a este método a usuarios con rol VETERINARIO.
    public ResponseEntity<AppointmentDto> addDiagnosis(
            @PathVariable Long appointmentId, // Obtiene el ID de la cita de la URL.
            @RequestBody DiagnosisDto diagnosisDto) {
        // Convierte el DTO de diagnóstico a un objeto de dominio.
        Diagnosis diagnosis = diagnosisMapper.toDomain(diagnosisDto);
        // Delega la lógica de negocio al caso de uso para añadir el diagnóstico a la cita.
        Appointment appointment = diagnosisUseCase.addDiagnosisToAppointment(appointmentId, diagnosis);
        // Convierte el objeto de dominio de la cita resultante a un DTO y lo devuelve en la respuesta.
        return ResponseEntity.ok(appointmentMapper.toDto(appointment));
    }
}
