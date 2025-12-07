package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.infrastructure.rest.dto.PetDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PetDtoMapper {
    Pet toDomain(PetDto dto);
    PetDto toDto(Pet domain);
}
