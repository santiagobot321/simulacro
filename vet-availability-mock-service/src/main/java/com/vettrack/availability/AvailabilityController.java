package com.vettrack.availability;

import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Controlador REST para el microservicio de mock de disponibilidad de veterinarios.
 * Expone un endpoint para simular la verificación de disponibilidad de un veterinario.
 *
 * Utiliza Lombok para reducir el boilerplate code en las clases DTO internas.
 */
@RestController // Marca la clase como un controlador REST.
public class AvailabilityController {

    /**
     * Endpoint POST para verificar la disponibilidad de un veterinario.
     * Simula la lógica de disponibilidad basándose en un hash de los datos de entrada.
     *
     * @param request Objeto AvailabilityRequest que contiene el ID del veterinario, fecha y hora.
     * @return Objeto AvailabilityResponse que indica si el veterinario está disponible y el motivo.
     */
    @PostMapping("/availability") // Mapea las solicitudes POST a la ruta "/availability".
    public AvailabilityResponse checkAvailability(@RequestBody AvailabilityRequest request) {
        // Combina los valores de veterinarioId, fecha y hora en una sola cadena.
        String combined = request.getVeterinarioId() + request.getFecha().toString() + request.getHora().toString();
        // Genera un hash de la cadena combinada.
        int hash = combined.hashCode();

        // La lógica de simulación: si el hash es par, el veterinario está disponible; si es impar, no.
        boolean available = hash % 2 == 0;
        String reason = available ? "Horario libre" : "Agenda ocupada";

        // Retorna la respuesta de disponibilidad.
        return new AvailabilityResponse(request.getVeterinarioId(), available, reason);
    }

    /**
     * Clase interna DTO para la solicitud de disponibilidad.
     * Contiene los parámetros necesarios para la consulta.
     *
     * Utiliza Lombok @Data para generar getters, setters, etc.
     */
    @Data
    static class AvailabilityRequest {
        private Long veterinarioId; // ID del veterinario.
        private LocalDate fecha;     // Fecha de la consulta.
        private LocalTime hora;      // Hora de la consulta.
    }

    /**
     * Clase interna DTO para la respuesta de disponibilidad.
     * Contiene el resultado de la consulta.
     *
     * Utiliza Lombok @Data para generar getters, setters, etc.
     */
    @Data
    static class AvailabilityResponse {
        private final Long veterinarioId; // ID del veterinario consultado.
        private final boolean disponible;  // Estado de disponibilidad.
        private final String motivo;       // Motivo de la disponibilidad.
    }
}
