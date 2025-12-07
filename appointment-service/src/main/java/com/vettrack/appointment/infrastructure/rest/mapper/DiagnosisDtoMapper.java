package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.infrastructure.rest.dto.DiagnosisDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DiagnosisDtoMapper {
    Diagnosis toDomain(DiagnosisDto dto);
    DiagnosisDto toDto(Diagnosis domain);
}
