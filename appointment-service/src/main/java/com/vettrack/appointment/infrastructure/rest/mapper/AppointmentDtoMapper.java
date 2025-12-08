package com.vettrack.appointment.infrastructure.rest.mapper;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.infrastructure.rest.dto.AppointmentDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Appointment`
 * y el DTO `AppointmentDto` utilizado en la capa REST.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 * `uses = {DiagnosisDtoMapper.class}` indica a MapStruct que debe usar otros mappers
 * para convertir los objetos anidados (Diagnosis) dentro de Appointment.
 */
@Mapper(componentModel = "spring", uses = {DiagnosisDtoMapper.class})
public interface AppointmentDtoMapper {

    /**
     * Convierte un Appointment (modelo de dominio) a un AppointmentDto (capa REST).
     * Se utilizan `@Mapping` para mapear propiedades anidadas o con nombres diferentes.
     * @param domain El objeto Appointment a convertir.
     * @return El AppointmentDto resultante.
     */
    @Mapping(source = "pet.id", target = "petId") // Mapea el ID de la mascota anidada a petId en el DTO.
    @Mapping(source = "veterinarian.id", target = "veterinarianId") // Mapea el ID del veterinario anidado a veterinarianId en el DTO.
    AppointmentDto toDto(Appointment domain);

    /**
     * Convierte un AppointmentDto (capa REST) a un Appointment (modelo de dominio).
     * Se utilizan `@Mapping` para mapear propiedades del DTO a objetos anidados en el dominio.
     * @param dto El AppointmentDto a convertir.
     * @return El objeto Appointment resultante.
     */
    @Mapping(source = "petId", target = "pet.id") // Mapea petId del DTO al ID de la mascota anidada en el dominio.
    @Mapping(source = "veterinarianId", target = "veterinarian.id") // Mapea veterinarianId del DTO al ID del veterinario anidado en el dominio.
    Appointment toDomain(AppointmentDto dto);
}
