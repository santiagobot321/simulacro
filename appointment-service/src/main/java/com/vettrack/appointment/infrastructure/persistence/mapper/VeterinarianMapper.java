package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Veterinarian;
import com.vettrack.appointment.infrastructure.persistence.entity.VeterinarianEntity;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Veterinarian`
 * y la entidad JPA `VeterinarianEntity`.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 */
@Mapper(componentModel = "spring")
public interface VeterinarianMapper {
    /**
     * Convierte una VeterinarianEntity (capa de infraestructura) a un Veterinarian (modelo de dominio).
     * @param entity La VeterinarianEntity a convertir.
     * @return El objeto Veterinarian resultante.
     */
    Veterinarian toDomain(VeterinarianEntity entity);

    /**
     * Convierte un Veterinarian (modelo de dominio) a una VeterinarianEntity (capa de infraestructura).
     * @param domain El objeto Veterinarian a convertir.
     * @return La VeterinarianEntity resultante.
     */
    VeterinarianEntity toEntity(Veterinarian domain);
}
