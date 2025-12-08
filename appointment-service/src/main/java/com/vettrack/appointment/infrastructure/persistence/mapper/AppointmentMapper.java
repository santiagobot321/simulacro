package com.vettrack.appointment.infrastructure.persistence.mapper;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.infrastructure.persistence.entity.AppointmentEntity;
import org.mapstruct.Mapper;

/**
 * Interfaz de mapeo (Mapper) para convertir entre el modelo de dominio `Appointment`
 * y la entidad JPA `AppointmentEntity`.
 *
 * Utiliza MapStruct, un generador de código que simplifica la implementación
 * de mappers de objetos.
 *
 * `componentModel = "spring"` hace que MapStruct genere un componente de Spring
 * (un bean) para esta interfaz, permitiendo su inyección automática.
 * `uses = {PetMapper.class, VeterinarianMapper.class, DiagnosisMapper.class}`
 * indica a MapStruct que debe usar otros mappers para convertir los objetos anidados
 * (Pet, Veterinarian, Diagnosis) dentro de Appointment.
 */
@Mapper(componentModel = "spring", uses = {PetMapper.class, VeterinarianMapper.class, DiagnosisMapper.class})
public interface AppointmentMapper {
    /**
     * Convierte una AppointmentEntity (capa de infraestructura) a un Appointment (modelo de dominio).
     * @param entity La AppointmentEntity a convertir.
     * @return El objeto Appointment resultante.
     */
    Appointment toDomain(AppointmentEntity entity);

    /**
     * Convierte un Appointment (modelo de dominio) a una AppointmentEntity (capa de infraestructura).
     * @param domain El objeto Appointment a convertir.
     * @return La AppointmentEntity resultante.
     */
    AppointmentEntity toEntity(Appointment domain);
}
