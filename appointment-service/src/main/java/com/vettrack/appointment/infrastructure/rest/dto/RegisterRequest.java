package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

/**
 * DTO (Data Transfer Object) para la solicitud de registro de usuario.
 * Contiene la información necesaria para crear una nueva cuenta de usuario en el sistema.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class RegisterRequest {
    private String username; // Nombre de usuario para la nueva cuenta.
    private String password; // Contraseña para la nueva cuenta.
}
