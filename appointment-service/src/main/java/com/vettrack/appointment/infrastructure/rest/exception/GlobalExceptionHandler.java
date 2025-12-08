package com.vettrack.appointment.infrastructure.rest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;

/**
 * Manejador global de excepciones para la API REST.
 * Utiliza `@RestControllerAdvice` para interceptar excepciones lanzadas por los controladores
 * y proporcionar respuestas de error estandarizadas, siguiendo el formato ProblemDetail (RFC 7807).
 */
@RestControllerAdvice // Anotación que combina @ControllerAdvice y @ResponseBody.
                      // Permite manejar excepciones globalmente en todos los controladores REST.
public class GlobalExceptionHandler {

    /**
     * Maneja las excepciones de tipo `IllegalArgumentException`.
     * Estas excepciones suelen indicar que un argumento pasado a un método es inválido.
     *
     * @param ex La excepción `IllegalArgumentException` capturada.
     * @return Un `ProblemDetail` con estado HTTP 400 Bad Request y detalles del error.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgumentException(IllegalArgumentException ex) {
        // Crea un ProblemDetail con el estado HTTP 400 y el mensaje de la excepción como detalle.
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problemDetail.setTitle("Invalid Request"); // Título descriptivo del problema.
        problemDetail.setType(URI.create("https://vettrack.com/errors/invalid-request")); // URI que identifica el tipo de problema.
        problemDetail.setProperty("timestamp", Instant.now()); // Añade una propiedad personalizada para la marca de tiempo.
        return problemDetail;
    }

    /**
     * Maneja las excepciones de tipo `IllegalStateException`.
     * Estas excepciones suelen indicar que un objeto se encuentra en un estado inapropiado
     * para la operación solicitada.
     *
     * @param ex La excepción `IllegalStateException` capturada.
     * @return Un `ProblemDetail` con estado HTTP 409 Conflict y detalles del error.
     */
    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail handleIllegalStateException(IllegalStateException ex) {
        // Crea un ProblemDetail con el estado HTTP 409 y el mensaje de la excepción como detalle.
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problemDetail.setTitle("Conflict"); // Título descriptivo del problema.
        problemDetail.setType(URI.create("https://vettrack.com/errors/conflict")); // URI que identifica el tipo de problema.
        problemDetail.setProperty("timestamp", Instant.now()); // Añade una propiedad personalizada para la marca de tiempo.
        return problemDetail;
    }

    // Se pueden añadir más manejadores de excepciones para otros tipos de errores
    // (ej. DataIntegrityViolationException, AccessDeniedException, MethodArgumentNotValidException, etc.)
    // para proporcionar respuestas ProblemDetail personalizadas y consistentes.
}
