package com.vettrack.appointment.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.stream.Collectors;

/**
 * Componente para la generación y validación de JSON Web Tokens (JWT).
 * Gestiona la creación de tokens para usuarios autenticados y la extracción
 * de información de tokens recibidos.
 */
@Component // Marca la clase como un componente de Spring.
public class JwtTokenProvider {

    private final String jwtSecret; // Clave secreta para firmar y verificar JWTs.
    private final int jwtExpirationInMs; // Tiempo de expiración de los JWTs en milisegundos.
    private final SecretKey key; // La clave secreta en formato SecretKey, derivada de jwtSecret.

    /**
     * Constructor que inyecta los valores de configuración desde `application.properties`.
     * La clave secreta se deriva del String `jwtSecret` para asegurar consistencia
     * en cada inicio de la aplicación.
     *
     * @param jwtSecret Valor de la propiedad `app.jwtSecret`.
     * @param jwtExpirationInMs Valor de la propiedad `app.jwtExpirationInMs`.
     */
    public JwtTokenProvider(@Value("${app.jwtSecret}") String jwtSecret,
                            @Value("${app.jwtExpirationInMs}") int jwtExpirationInMs) {
        this.jwtSecret = jwtSecret;
        this.jwtExpirationInMs = jwtExpirationInMs;
        // Derivamos la clave del String secreto.
        // `Keys.hmacShaKeyFor` crea una SecretKey a partir de un array de bytes.
        // Esto asegura que la clave sea la misma en cada inicio y cumpla con los requisitos de longitud.
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /**
     * Genera un token JWT para un usuario autenticado.
     * El token incluye el nombre de usuario como "subject" y los roles como "claims".
     *
     * @param authentication Objeto Authentication que contiene los detalles del usuario autenticado.
     * @return El token JWT generado como una cadena.
     */
    public String generateToken(Authentication authentication) {
        // Extrae los roles (autoridades) del usuario y los une en una cadena separada por comas.
        String authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        // Construye el JWT.
        return Jwts.builder()
                .setSubject(authentication.getName()) // Establece el nombre de usuario como el "subject" del token.
                .claim("roles", authorities) // Añade los roles como un "claim" personalizado.
                .setIssuedAt(new Date()) // Establece la fecha de emisión del token.
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationInMs)) // Establece la fecha de expiración.
                .signWith(key) // Firma el token con la clave secreta.
                .compact(); // Compacta el token en su formato final de cadena.
    }

    /**
     * Extrae el nombre de usuario del token JWT.
     *
     * @param token El token JWT del cual extraer el nombre de usuario.
     * @return El nombre de usuario (subject) del token.
     */
    public String getUsernameFromJWT(String token) {
        // Parsea el token JWT usando la clave secreta y extrae los "claims".
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key) // Especifica la clave para verificar la firma del token.
                .build()
                .parseClaimsJws(token) // Parsea el token y valida su firma.
                .getBody(); // Obtiene el cuerpo (payload) del token.
        return claims.getSubject(); // Retorna el "subject", que es el nombre de usuario.
    }

    /**
     * Valida la integridad y autenticidad de un token JWT.
     *
     * @param authToken El token JWT a validar.
     * @return `true` si el token es válido, `false` en caso contrario.
     */
    public boolean validateToken(String authToken) {
        try {
            // Intenta parsear y validar el token usando la clave secreta.
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(authToken);
            return true; // Si no hay excepciones, el token es válido.
        } catch (Exception ex) {
            // En un entorno de producción, se debería loggear la excepción para depuración.
            // Por ejemplo: logger.error("Invalid JWT token", ex);
            return false; // Si ocurre una excepción (ej. token expirado, firma inválida), el token no es válido.
        }
    }
}
