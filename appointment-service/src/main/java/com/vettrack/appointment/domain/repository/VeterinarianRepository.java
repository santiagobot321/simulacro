package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Veterinarian;

import java.util.Optional;

/**
 * Interfaz de repositorio (puerto de salida) para la entidad Veterinarian.
 * Define las operaciones que el dominio necesita para interactuar con la persistencia
 * de objetos Veterinarian, sin especificar cómo se implementan esas operaciones.
 * Esto es clave en la Arquitectura Hexagonal: el dominio define qué necesita,
 * y la infraestructura (adaptadores) se encarga del cómo.
 */
public interface VeterinarianRepository {
    /**
     * Busca un veterinario por su identificador único.
     * @param id El ID del veterinario a buscar.
     * @return Un Optional que contiene el veterinario si se encuentra, o vacío si no.
     */
    Optional<Veterinarian> findById(Long id);
}
