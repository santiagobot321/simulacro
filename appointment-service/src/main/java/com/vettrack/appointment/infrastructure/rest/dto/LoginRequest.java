package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

/**
 * DTO (Data Transfer Object) para la solicitud de inicio de sesión (login).
 * Contiene las credenciales (nombre de usuario y contraseña) enviadas por el cliente
 * para autenticarse en el sistema.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Data // Genera getters, setters, toString, equals y hashCode.
public class LoginRequest {
    private String username; // Nombre de usuario.
    private String password; // Contraseña.
}
