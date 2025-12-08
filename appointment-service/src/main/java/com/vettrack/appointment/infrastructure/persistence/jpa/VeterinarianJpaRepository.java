package com.vettrack.appointment.infrastructure.persistence.jpa;

import com.vettrack.appointment.infrastructure.persistence.entity.VeterinarianEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interfaz de repositorio JPA para la entidad VeterinarianEntity.
 * Extiende JpaRepository de Spring Data JPA, lo que proporciona automáticamente
 * métodos CRUD (Create, Read, Update, Delete) básicos para VeterinarianEntity.
 *
 * Esta interfaz actúa como un adaptador de la capa de infraestructura,
 * implementando el puerto de salida `VeterinarianRepository` del dominio.
 */
public interface VeterinarianJpaRepository extends JpaRepository<VeterinarianEntity, Long> {
    // Spring Data JPA generará automáticamente la implementación de esta interfaz
    // en tiempo de ejecución. No se necesita código adicional aquí para las operaciones básicas.
}
