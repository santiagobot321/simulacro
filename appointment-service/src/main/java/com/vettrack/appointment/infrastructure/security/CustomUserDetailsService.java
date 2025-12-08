package com.vettrack.appointment.infrastructure.security;

import com.vettrack.appointment.infrastructure.persistence.jpa.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

/**
 * Implementación personalizada de `UserDetailsService` de Spring Security.
 * Esta clase es responsable de cargar los detalles de un usuario (incluyendo sus roles)
 * desde la base de datos, basándose en el nombre de usuario.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Service // Marca la clase como un componente de servicio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class CustomUserDetailsService implements UserDetailsService {

    // Inyección del repositorio JPA para acceder a la información de los usuarios.
    private final UserJpaRepository userRepository;

    /**
     * Carga los detalles de un usuario por su nombre de usuario.
     * Este método es invocado por Spring Security durante el proceso de autenticación.
     *
     * @param username El nombre de usuario del usuario a cargar.
     * @return Un objeto `UserDetails` que contiene la información del usuario.
     * @throws UsernameNotFoundException Si el usuario no se encuentra en la base de datos.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca el usuario en la base de datos por su nombre de usuario.
        return userRepository.findByUsername(username)
                .map(user -> new User( // Si el usuario se encuentra, lo mapea a un objeto UserDetails de Spring Security.
                        user.getUsername(), // Nombre de usuario.
                        user.getPassword(), // Contraseña (ya encriptada).
                        // Mapea los roles del usuario a objetos SimpleGrantedAuthority.
                        user.getRoles().stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList())))
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username)); // Si no se encuentra, lanza una excepción.
    }
}
