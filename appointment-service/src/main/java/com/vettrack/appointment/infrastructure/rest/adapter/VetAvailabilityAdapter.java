package com.vettrack.appointment.infrastructure.rest.adapter;

import com.vettrack.appointment.domain.port.VetAvailabilityPort;
import com.vettrack.appointment.infrastructure.rest.client.VetAvailabilityClient;
import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class VetAvailabilityAdapter implements VetAvailabilityPort {

    private final VetAvailabilityClient client;

    @Override
    public boolean isVetAvailable(Long vetId, LocalDate date, LocalTime time) {
        var request = AvailabilityRequest.builder()
                .veterinarioId(vetId)
                .fecha(date)
                .hora(time)
                .build();
        var response = client.checkAvailability(request);
        return response.isDisponible();
    }
}
