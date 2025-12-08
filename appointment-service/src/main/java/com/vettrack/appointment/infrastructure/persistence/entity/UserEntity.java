package com.vettrack.appointment.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * Entidad JPA que representa un Usuario en la base de datos.
 * Esta clase se utiliza para la autenticación y autorización en el sistema.
 *
 * Utiliza Lombok para reducir el boilerplate code.
 */
@Entity // Marca la clase como una entidad JPA.
@Table(name = "users") // Especifica el nombre de la tabla en la base de datos.
@Data // Genera getters, setters, toString, equals y hashCode.
@NoArgsConstructor // Genera un constructor sin argumentos.
@AllArgsConstructor // Genera un constructor con todos los argumentos.
@Builder // Proporciona un patrón de construcción para crear instancias de la clase.
public class UserEntity {
    @Id // Marca el campo como la clave primaria de la entidad.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura la generación automática de valores para la clave primaria.
    private Long id;

    @Column(unique = true) // Asegura que el nombre de usuario sea único en la base de datos.
    private String username; // Nombre de usuario para el login.
    private String password; // Contraseña del usuario (debe estar encriptada).

    // Colección de roles asociados a este usuario.
    // @ElementCollection se usa para colecciones de tipos básicos o embebibles.
    // @CollectionTable define la tabla de unión para la colección de roles.
    // @Column(name = "role") especifica el nombre de la columna que almacenará los roles.
    // 'fetch = FetchType.EAGER' carga los roles inmediatamente con el usuario.
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    private Set<String> roles; // Conjunto de roles (ej. "ROLE_DUENO", "ROLE_VETERINARIO", "ROLE_ADMIN").
}
