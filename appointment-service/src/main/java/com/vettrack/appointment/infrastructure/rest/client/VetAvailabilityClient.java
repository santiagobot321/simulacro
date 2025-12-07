package com.vettrack.appointment.infrastructure.rest.client;

import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityRequest;
import com.vettrack.appointment.infrastructure.rest.client.dto.AvailabilityResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "vet-availability-service", url = "${vet-availability-service.url}")
public interface VetAvailabilityClient {

    @PostMapping("/availability")
    AvailabilityResponse checkAvailability(@RequestBody AvailabilityRequest request);
}
