package com.vettrack.appointment.infrastructure.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Clase de configuración de seguridad para la aplicación Spring Boot.
 * Define las reglas de autorización, el manejo de JWT y la configuración del PasswordEncoder.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Configuration // Marca la clase como una fuente de definiciones de beans.
@EnableWebSecurity // Habilita la configuración de seguridad web de Spring Security.
@EnableMethodSecurity // Habilita la seguridad a nivel de método con anotaciones como @PreAuthorize.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class SecurityConfig {

    // Inyección del filtro de autenticación JWT personalizado.
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * Define el bean `PasswordEncoder` que se utilizará para encriptar y verificar contraseñas.
     * Se recomienda BCryptPasswordEncoder por su robustez.
     *
     * @return Una instancia de `BCryptPasswordEncoder`.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Expone el `AuthenticationManager` como un bean.
     * El `AuthenticationManager` es utilizado para autenticar usuarios (ej. en el AuthController).
     *
     * @param authenticationConfiguration Configuración de autenticación de Spring Security.
     * @return Una instancia de `AuthenticationManager`.
     * @throws Exception Si ocurre un error al obtener el `AuthenticationManager`.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Configura la cadena de filtros de seguridad HTTP.
     * Define cómo Spring Security debe manejar las solicitudes HTTP, incluyendo CSRF,
     * gestión de sesiones, reglas de autorización y la adición del filtro JWT.
     *
     * @param http Objeto HttpSecurity para configurar la seguridad.
     * @return Una instancia de `SecurityFilterChain`.
     * @throws Exception Si ocurre un error durante la configuración.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Deshabilita la protección CSRF (Cross-Site Request Forgery)
                // ya que estamos usando autenticación basada en tokens (JWT) que es stateless.
                .csrf(csrf -> csrf.disable())
                // Configura la gestión de sesiones como STATELESS.
                // Esto significa que Spring Security no creará ni usará sesiones HTTP,
                // lo cual es esencial para una API RESTful con JWT.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Define las reglas de autorización para las solicitudes HTTP.
                .authorizeHttpRequests(auth -> auth
                        // Permite el acceso sin autenticación a los endpoints de autenticación.
                        .requestMatchers("/auth/**").permitAll()
                        // Cualquier otra solicitud requiere autenticación.
                        .anyRequest().authenticated()
                );

        // Añade el filtro de autenticación JWT personalizado antes del filtro
        // UsernamePasswordAuthenticationFilter de Spring Security.
        // Esto asegura que el token JWT se procese primero para autenticar al usuario.
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build(); // Construye y devuelve la cadena de filtros de seguridad.
    }
}
