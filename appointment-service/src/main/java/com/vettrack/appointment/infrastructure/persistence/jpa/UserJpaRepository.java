package com.vettrack.appointment.infrastructure.persistence.jpa;

import com.vettrack.appointment.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Interfaz de repositorio JPA para la entidad UserEntity.
 * Extiende JpaRepository de Spring Data JPA, lo que proporciona automáticamente
 * métodos CRUD (Create, Read, Update, Delete) básicos para UserEntity.
 *
 * Esta interfaz es utilizada por la capa de seguridad para acceder a la información de usuarios.
 */
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    /**
     * Busca un usuario por su nombre de usuario.
     * @param username El nombre de usuario a buscar.
     * @return Un Optional que contiene el UserEntity si se encuentra, o vacío si no.
     */
    Optional<UserEntity> findByUsername(String username);
}
