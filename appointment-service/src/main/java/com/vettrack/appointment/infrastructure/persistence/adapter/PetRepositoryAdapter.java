package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.domain.repository.PetRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.PetJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.PetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Adaptador de persistencia para el repositorio de Mascotas.
 * Implementa el puerto de salida `PetRepository` del dominio,
 * utilizando `PetJpaRepository` de Spring Data JPA para interactuar con la base de datos.
 *
 * Esta clase es parte de la capa de infraestructura en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Repository // Marca la clase como un componente de repositorio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class PetRepositoryAdapter implements PetRepository {

    // Inyección del repositorio JPA para PetEntity.
    private final PetJpaRepository jpaRepository;
    // Inyección del mapper para convertir entre el modelo de dominio y la entidad JPA.
    private final PetMapper mapper;

    /**
     * Guarda una mascota en la base de datos.
     * Convierte el objeto de dominio `Pet` a `PetEntity`, lo guarda usando JPA,
     * y luego convierte la `PetEntity` guardada de nuevo a `Pet` de dominio.
     * @param pet La mascota de dominio a guardar.
     * @return La mascota de dominio guardada.
     */
    @Override
    public Pet save(Pet pet) {
        var entity = mapper.toEntity(pet); // Convierte a entidad JPA.
        var savedEntity = jpaRepository.save(entity); // Guarda usando JPA.
        return mapper.toDomain(savedEntity); // Convierte de nuevo a dominio.
    }

    /**
     * Busca una mascota por su ID en la base de datos.
     * @param id El ID de la mascota.
     * @return Un Optional que contiene la mascota de dominio si se encuentra.
     */
    @Override
    public Optional<Pet> findById(Long id) {
        return jpaRepository.findById(id) // Busca la entidad JPA.
                .map(mapper::toDomain); // Si se encuentra, la convierte a dominio.
    }
}
