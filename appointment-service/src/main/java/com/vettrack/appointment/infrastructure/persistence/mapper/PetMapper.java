package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.infrastructure.persistence.entity.PetEntity;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Pet`
 * y la entidad JPA `PetEntity`.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 */
@Mapper(componentModel = "spring")
public interface PetMapper {
    /**
     * Convierte una PetEntity (capa de infraestructura) a un Pet (modelo de dominio).
     * @param entity La PetEntity a convertir.
     * @return El objeto Pet resultante.
     */
    Pet toDomain(PetEntity entity);

    /**
     * Convierte un Pet (modelo de dominio) a una PetEntity (capa de infraestructura).
     * @param domain El objeto Pet a convertir.
     * @return La PetEntity resultante.
     */
    PetEntity toEntity(Pet domain);
}
