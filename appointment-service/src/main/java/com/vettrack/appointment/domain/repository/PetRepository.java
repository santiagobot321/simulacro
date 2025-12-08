package com.vettrack.appointment.domain.repository;

import com.vettrack.appointment.domain.model.Pet;

import java.util.Optional;

/**
 * Interfaz de repositorio (puerto de salida) para la entidad Pet.
 * Define las operaciones que el dominio necesita para interactuar con la persistencia
 * de objetos Pet, sin especificar cómo se implementan esas operaciones.
 * Esto es clave en la Arquitectura Hexagonal: el dominio define qué necesita,
 * y la infraestructura (adaptadores) se encarga del cómo.
 */
public interface PetRepository {
    /**
     * Guarda una mascota en el sistema de persistencia.
     * Si la mascota ya existe (tiene ID), la actualiza; de lo contrario, la crea.
     * @param pet La mascota a guardar.
     * @return La mascota guardada, posiblemente con un ID generado.
     */
    Pet save(Pet pet);

    /**
     * Busca una mascota por su identificador único.
     * @param id El ID de la mascota a buscar.
     * @return Un Optional que contiene la mascota si se encuentra, o vacío si no.
     */
    Optional<Pet> findById(Long id);
}
