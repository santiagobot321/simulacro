package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.infrastructure.rest.dto.DiagnosisDto;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Diagnosis`
 * y el DTO `DiagnosisDto` utilizado en la capa REST.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 */
@Mapper(componentModel = "spring")
public interface DiagnosisDtoMapper {
    /**
     * Convierte un DiagnosisDto (capa REST) a un Diagnosis (modelo de dominio).
     * @param dto El DiagnosisDto a convertir.
     * @return El objeto Diagnosis resultante.
     */
    Diagnosis toDomain(DiagnosisDto dto);

    /**
     * Convierte un Diagnosis (modelo de dominio) a un DiagnosisDto (capa REST).
     * @param domain El objeto Diagnosis a convertir.
     * @return El DiagnosisDto resultante.
     */
    DiagnosisDto toDto(Diagnosis domain);
}
