package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Veterinarian;
import com.vettrack.appointment.infrastructure.persistence.entity.VeterinarianEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VeterinarianMapper {
    Veterinarian toDomain(VeterinarianEntity entity);
    VeterinarianEntity toEntity(Veterinarian domain);
}
