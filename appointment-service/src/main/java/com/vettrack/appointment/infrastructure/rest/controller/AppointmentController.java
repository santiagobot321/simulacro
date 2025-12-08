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

/**
 * Controlador REST para la gestión de citas médicas.
 * Expone endpoints HTTP para interactuar con las funcionalidades relacionadas con las citas.
 * Actúa como un adaptador de entrada (driving adapter) en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@RestController // Marca la clase como un controlador REST, lo que significa que maneja solicitudes HTTP.
@RequestMapping("/appointments") // Define la ruta base para todos los endpoints en este controlador.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class AppointmentController {

    // Inyección del caso de uso de citas para delegar la lógica de negocio.
    private final AppointmentUseCase appointmentUseCase;
    // Inyección del mapper para convertir entre DTOs y modelos de dominio.
    private final AppointmentDtoMapper mapper;

    /**
     * Endpoint para solicitar una nueva cita médica.
     * Accesible solo para usuarios con el rol 'DUENO'.
     *
     * @param appointmentDto El DTO de la cita a solicitar, recibido en el cuerpo de la solicitud.
     * @return ResponseEntity con el DTO de la cita solicitada (confirmada o rechazada) y un estado HTTP 200 OK.
     */
    @PostMapping // Mapea las solicitudes POST a la ruta "/appointments".
    @PreAuthorize("hasRole('DUENO')") // Restringe el acceso a este método a usuarios con rol DUENO.
    public ResponseEntity<AppointmentDto> requestAppointment(@RequestBody AppointmentDto appointmentDto) {
        // Convierte el DTO de entrada a un objeto de dominio.
        Appointment appointment = mapper.toDomain(appointmentDto);
        // Delega la lógica de negocio al caso de uso.
        Appointment requestedAppointment = appointmentUseCase.requestAppointment(appointment);
        // Convierte el objeto de dominio resultante a un DTO y lo devuelve en la respuesta.
        return ResponseEntity.ok(mapper.toDto(requestedAppointment));
    }
}
