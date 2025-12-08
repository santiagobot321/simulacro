package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.infrastructure.persistence.entity.DiagnosisEntity;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Diagnosis`
 * y la entidad JPA `DiagnosisEntity`.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 */
@Mapper(componentModel = "spring")
public interface DiagnosisMapper {
    /**
     * Convierte una DiagnosisEntity (capa de infraestructura) a un Diagnosis (modelo de dominio).
     * @param entity La DiagnosisEntity a convertir.
     * @return El objeto Diagnosis resultante.
     */
    Diagnosis toDomain(DiagnosisEntity entity);

    /**
     * Convierte un Diagnosis (modelo de dominio) a una DiagnosisEntity (capa de infraestructura).
     * @param domain El objeto Diagnosis a convertir.
     * @return La DiagnosisEntity resultante.
     */
    DiagnosisEntity toEntity(Diagnosis domain);
}
