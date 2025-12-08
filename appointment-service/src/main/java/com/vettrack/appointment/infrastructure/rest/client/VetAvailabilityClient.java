package com.vettrack.appointment.infrastructure.rest.client;

import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityRequest;
import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Cliente Feign para el microservicio `vet-availability-mock-service`.
 * Esta interfaz define el contrato para realizar llamadas REST al servicio externo.
 *
 * `@FeignClient` configura este cliente:
 * - `name`: Un nombre lógico para el servicio (usado para descubrimiento de servicios, aunque aquí se usa `url`).
 * - `url`: La URL base del servicio externo. Se obtiene de la propiedad `vet-availability-service.url`
 *          en `application.properties` (o variables de entorno).
 */
@FeignClient(name = "vet-availability-service", url = "${vet-availability-service.url}")
public interface VetAvailabilityClient {

    /**
     * Realiza una solicitud POST al endpoint `/availability` del servicio externo
     * para verificar la disponibilidad de un veterinario.
     *
     * @param request Objeto AvailabilityRequest que contiene el ID del veterinario, fecha y hora.
     * @return Objeto AvailabilityResponse que indica si el veterinario está disponible y el motivo.
     */
    @PostMapping("/availability")
    AvailabilityResponse checkAvailability(@RequestBody AvailabilityRequest request);
}
