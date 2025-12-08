package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.AppointmentJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.AppointmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Adaptador de persistencia para el repositorio de Citas.
 * Implementa el puerto de salida `AppointmentRepository` del dominio,
 * utilizando `AppointmentJpaRepository` de Spring Data JPA para interactuar con la base de datos.
 *
 * Esta clase es parte de la capa de infraestructura en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Repository // Marca la clase como un componente de repositorio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class AppointmentRepositoryAdapter implements AppointmentRepository {

    // Inyección del repositorio JPA para AppointmentEntity.
    private final AppointmentJpaRepository jpaRepository;
    // Inyección del mapper para convertir entre el modelo de dominio y la entidad JPA.
    private final AppointmentMapper mapper;

    /**
     * Guarda una cita en la base de datos.
     * Convierte el objeto de dominio `Appointment` a `AppointmentEntity`, lo guarda usando JPA,
     * y luego convierte la `AppointmentEntity` guardada de nuevo a `Appointment` de dominio.
     * @param appointment La cita de dominio a guardar.
     * @return La cita de dominio guardada.
     */
    @Override
    public Appointment save(Appointment appointment) {
        var entity = mapper.toEntity(appointment); // Convierte a entidad JPA.
        var savedEntity = jpaRepository.save(entity); // Guarda usando JPA.
        return mapper.toDomain(savedEntity); // Convierte de nuevo a dominio.
    }

    /**
     * Busca una cita por su ID en la base de datos.
     * @param id El ID de la cita.
     * @return Un Optional que contiene la cita de dominio si se encuentra.
     */
    @Override
    public Optional<Appointment> findById(Long id) {
        return jpaRepository.findById(id) // Busca la entidad JPA.
                .map(mapper::toDomain); // Si se encuentra, la convierte a dominio.
    }
}
