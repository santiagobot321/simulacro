package com.vettrack.availability;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación para el microservicio de mock de disponibilidad de veterinarios.
 *
 * Esta clase arranca la aplicación Spring Boot.
 * Es un servicio ligero que no utiliza JPA ni seguridad, solo expone un endpoint REST.
 */
@SpringBootApplication // Anotación que marca esta clase como una aplicación Spring Boot.
                       // Equivale a @Configuration, @EnableAutoConfiguration y @ComponentScan.
public class VetAvailabilityMockServiceApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     *
     * @param args Argumentos de línea de comandos pasados a la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(VetAvailabilityMockServiceApplication.class, args);
    }

}
