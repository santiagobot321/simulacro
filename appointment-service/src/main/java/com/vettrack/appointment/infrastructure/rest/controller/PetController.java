package com.vettrack.appointment.infrastructure.rest.controller;

import com.vettrack.appointment.application.usecase.PetUseCase;
import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.infrastructure.rest.mapper.PetDtoMapper;
import com.vettrack.appointment.infrastructure.rest.dto.PetDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para la gestión de mascotas.
 * Expone endpoints HTTP para interactuar con las funcionalidades relacionadas con las mascotas.
 * Actúa como un adaptador de entrada (driving adapter) en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@RestController // Marca la clase como un controlador REST, lo que significa que maneja solicitudes HTTP.
@RequestMapping("/pets") // Define la ruta base para todos los endpoints en este controlador.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class PetController {

    // Inyección del caso de uso de mascotas para delegar la lógica de negocio.
    private final PetUseCase petUseCase;
    // Inyección del mapper para convertir entre DTOs y modelos de dominio.
    private final PetDtoMapper mapper;

    /**
     * Endpoint para registrar una nueva mascota.
     * Accesible solo para usuarios con roles 'ADMIN' o 'DUENO'.
     *
     * @param petDto El DTO de la mascota a registrar, recibido en el cuerpo de la solicitud.
     * @return ResponseEntity con el DTO de la mascota registrada y un estado HTTP 200 OK.
     */
    @PostMapping // Mapea las solicitudes POST a la ruta "/pets".
    @PreAuthorize("hasAnyRole('ADMIN', 'DUENO')") // Restringe el acceso a este método a usuarios con rol ADMIN o DUENO.
    public ResponseEntity<PetDto> registerPet(@RequestBody PetDto petDto) {
        // Convierte el DTO de entrada a un objeto de dominio.
        Pet pet = mapper.toDomain(petDto);
        // Delega la lógica de negocio al caso de uso.
        Pet registeredPet = petUseCase.registerPet(pet);
        // Convierte el objeto de dominio resultante a un DTO y lo devuelve en la respuesta.
        return ResponseEntity.ok(mapper.toDto(registeredPet));
    }
}
