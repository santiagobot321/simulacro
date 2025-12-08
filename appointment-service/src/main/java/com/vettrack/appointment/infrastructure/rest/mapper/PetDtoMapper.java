package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.infrastructure.rest.dto.PetDto;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Pet`
 * y el DTO `PetDto` utilizado en la capa REST.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 */
@Mapper(componentModel = "spring")
public interface PetDtoMapper {
    /**
     * Convierte un PetDto (capa REST) a un Pet (modelo de dominio).
     * @param dto El PetDto a convertir.
     * @return El objeto Pet resultante.
     */
    Pet toDomain(PetDto dto);

    /**
     * Convierte un Pet (modelo de dominio) a un PetDto (capa REST).
     * @param domain El objeto Pet a convertir.
     * @return El PetDto resultante.
     */
    PetDto toDto(Pet domain);
}
