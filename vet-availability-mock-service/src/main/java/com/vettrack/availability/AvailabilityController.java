package com.vettrack.availability;

import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalTime;

@RestController
public class AvailabilityController {

    @PostMapping("/availability")
    public AvailabilityResponse checkAvailability(@RequestBody AvailabilityRequest request) {
        String combined = request.getVeterinarioId() + request.getFecha().toString() + request.getHora().toString();
        int hash = combined.hashCode();

        boolean available = hash % 2 == 0;
        String reason = available ? "Horario libre" : "Agenda ocupada";

        return new AvailabilityResponse(request.getVeterinarioId(), available, reason);
    }

    @Data
    static class AvailabilityRequest {
        private Long veterinarioId;
        private LocalDate fecha;
        private LocalTime hora;
    }

    @Data
    static class AvailabilityResponse {
        private final Long veterinarioId;
        private final boolean disponible;
        private final String motivo;
    }
}
