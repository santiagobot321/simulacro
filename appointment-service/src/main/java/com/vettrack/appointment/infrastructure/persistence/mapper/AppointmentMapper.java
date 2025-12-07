package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.infrastructure.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PetMapper.class, VeterinarianMapper.class, DiagnosisMapper.class})
public interface AppointmentMapper {
    Appointment toDomain(AppointmentEntity entity);
    AppointmentEntity toEntity(Appointment domain);
}
