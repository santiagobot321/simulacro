package com.vettrack.appointment.infrastructure.rest.controller;

import com.vettrack.appointment.application.usecase.PetUseCase;
import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.infrastructure.rest.mapper.PetDtoMapper;
import com.vettrack.appointment.infrastructure.rest.dto.PetDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetUseCase petUseCase;
    private final PetDtoMapper mapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DUENO')")
    public ResponseEntity<PetDto> registerPet(@RequestBody PetDto petDto) {
        Pet pet = mapper.toDomain(petDto);
        Pet registeredPet = petUseCase.registerPet(pet);
        return ResponseEntity.ok(mapper.toDto(registeredPet));
    }
}
