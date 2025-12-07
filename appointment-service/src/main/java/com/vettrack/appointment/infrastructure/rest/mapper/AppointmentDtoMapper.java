package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.infrastructure.rest.dto.AppointmentDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {DiagnosisDtoMapper.class})
public interface AppointmentDtoMapper {

    @Mapping(source = "pet.id", target = "petId")
    @Mapping(source = "veterinarian.id", target = "veterinarianId")
    AppointmentDto toDto(Appointment domain);

    @Mapping(source = "petId", target = "pet.id")
    @Mapping(source = "veterinarianId", target = "veterinarian.id")
    Appointment toDomain(AppointmentDto dto);
}
