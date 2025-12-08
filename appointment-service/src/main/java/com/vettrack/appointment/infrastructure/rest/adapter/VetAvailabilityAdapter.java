package com.vettrack.appointment.infrastructure.rest.adapter;

import com.vettrack.appointment.domain.port.VetAvailabilityPort;
import com.vettrack.appointment.infrastructure.rest.client.VetAvailabilityClient;
import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Adaptador REST para el puerto de salida `VetAvailabilityPort`.
 * Implementa la interfaz del puerto de dominio utilizando un cliente Feign
 * para comunicarse con el microservicio `vet-availability-mock-service`.
 *
 * Esta clase es parte de la capa de infraestructura en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Component // Marca la clase como un componente de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class VetAvailabilityAdapter implements VetAvailabilityPort {

    // Inyección del cliente Feign para el servicio de disponibilidad.
    private final VetAvailabilityClient client;

    /**
     * Implementación del método `isVetAvailable` del puerto de dominio.
     * Construye una solicitud de disponibilidad, la envía al servicio externo
     * a través del cliente Feign y procesa la respuesta.
     *
     * @param vetId El ID del veterinario a consultar.
     * @param date La fecha para la cual se consulta la disponibilidad.
     * @param time La hora para la cual se consulta la disponibilidad.
     * @return `true` si el veterinario está disponible según el servicio externo, `false` en caso contrario.
     */
    @Override
    public boolean isVetAvailable(Long vetId, LocalDate date, LocalTime time) {
        // Construye el objeto de solicitud para el cliente Feign.
        var request = AvailabilityRequest.builder()
                .veterinarioId(vetId)
                .fecha(date)
                .hora(time)
                .build();
        
        // Realiza la llamada al servicio externo y obtiene la respuesta.
        var response = client.checkAvailability(request);
        
        // Retorna el estado de disponibilidad del veterinario.
        return response.isDisponible();
    }
}
