package com.vettrack.appointment.infrastructure.persistence.adapter;

import com.vettrack.appointment.domain.model.Veterinarian;
import com.vettrack.appointment.domain.repository.VeterinarianRepository;
import com.vettrack.appointment.infrastructure.persistence.jpa.VeterinarianJpaRepository;
import com.vettrack.appointment.infrastructure.persistence.mapper.VeterinarianMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Adaptador de persistencia para el repositorio de Veterinarios.
 * Implementa el puerto de salida `VeterinarianRepository` del dominio,
 * utilizando `VeterinarianJpaRepository` de Spring Data JPA para interactuar con la base de datos.
 *
 * Esta clase es parte de la capa de infraestructura en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Repository // Marca la clase como un componente de repositorio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class VeterinarianRepositoryAdapter implements VeterinarianRepository {

    // Inyección del repositorio JPA para VeterinarianEntity.
    private final VeterinarianJpaRepository jpaRepository;
    // Inyección del mapper para convertir entre el modelo de dominio y la entidad JPA.
    private final VeterinarianMapper mapper;

    /**
     * Busca un veterinario por su ID en la base de datos.
     * @param id El ID del veterinario.
     * @return Un Optional que contiene el veterinario de dominio si se encuentra.
     */
    @Override
    public Optional<Veterinarian> findById(Long id) {
        return jpaRepository.findById(id) // Busca la entidad JPA.
                .map(mapper::toDomain); // Si se encuentra, la convierte a dominio.
    }
}
