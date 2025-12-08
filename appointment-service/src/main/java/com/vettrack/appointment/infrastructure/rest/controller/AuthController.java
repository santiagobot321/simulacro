package com.vettrack.appointment.infrastructure.rest.controller;

import com.vettrack.appointment.infrastructure.persistence.entity.UserEntity;
import com.vettrack.appointment.infrastructure.persistence.jpa.UserJpaRepository;
import com.vettrack.appointment.infrastructure.rest.dto.LoginRequest;
import com.vettrack.appointment.infrastructure.rest.dto.RegisterRequest;
import com.vettrack.appointment.infrastructure.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

/**
 * Controlador REST para la autenticación y registro de usuarios.
 * Expone endpoints para que los usuarios puedan registrarse y obtener tokens JWT.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@RestController // Marca la clase como un controlador REST.
@RequestMapping("/auth") // Define la ruta base para todos los endpoints de autenticación.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class AuthController {

    // Inyección del AuthenticationManager de Spring Security para autenticar usuarios.
    private final AuthenticationManager authenticationManager;
    // Inyección del repositorio JPA para interactuar con la entidad UserEntity.
    private final UserJpaRepository userRepository;
    // Inyección del codificador de contraseñas para encriptar las contraseñas de los usuarios.
    private final PasswordEncoder passwordEncoder;
    // Inyección del proveedor de tokens JWT para generar y validar tokens.
    private final JwtTokenProvider tokenProvider;

    /**
     * Endpoint para iniciar sesión y obtener un token JWT.
     *
     * @param loginRequest DTO con el nombre de usuario y la contraseña.
     * @return ResponseEntity con el token JWT si la autenticación es exitosa.
     */
    @PostMapping("/login") // Mapea las solicitudes POST a "/auth/login".
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // Autentica al usuario usando el AuthenticationManager.
        // Si las credenciales son incorrectas, lanzará una excepción de autenticación.
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // Genera un token JWT para el usuario autenticado.
        String jwt = tokenProvider.generateToken(authentication);
        // Devuelve el token en la respuesta.
        return ResponseEntity.ok(new JwtAuthenticationResponse(jwt));
    }

    /**
     * Endpoint para registrar un nuevo usuario en el sistema.
     * Por defecto, los usuarios registrados a través de este endpoint obtienen el rol "ROLE_DUENO".
     *
     * @param registerRequest DTO con el nombre de usuario y la contraseña para el nuevo usuario.
     * @return ResponseEntity con un mensaje de éxito o un error si el nombre de usuario ya existe.
     */
    @PostMapping("/register") // Mapea las solicitudes POST a "/auth/register".
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {
        // Verifica si el nombre de usuario ya está en uso.
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username is already taken!");
        }

        // Crea una nueva entidad de usuario.
        UserEntity user = new UserEntity();
        user.setUsername(registerRequest.getUsername());
        // Encripta la contraseña antes de guardarla.
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        // Asigna el rol por defecto.
        user.setRoles(Set.of("ROLE_DUENO")); // Default role

        // Guarda el nuevo usuario en la base de datos.
        userRepository.save(user);

        // Devuelve un mensaje de éxito.
        return ResponseEntity.ok("User registered successfully!");
    }

    /**
     * Clase interna para la respuesta de autenticación, que contiene el token JWT.
     * @param accessToken El token JWT generado.
     */
    private record JwtAuthenticationResponse(String accessToken) {
    }
}
