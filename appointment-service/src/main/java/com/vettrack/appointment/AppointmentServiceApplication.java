package com.vettrack.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Clase principal de la aplicación para el microservicio de gestión de citas (Appointment Service).
 *
 * Esta clase arranca la aplicación Spring Boot y configura las funcionalidades clave.
 */
@SpringBootApplication // Anotación que marca esta clase como una aplicación Spring Boot.
                       // Equivale a @Configuration, @EnableAutoConfiguration y @ComponentScan.
@EnableFeignClients    // Habilita los clientes Feign en la aplicación. Feign es un cliente HTTP declarativo
                       // que simplifica la creación de interfaces RESTful para comunicarse con otros microservicios.
public class AppointmentServiceApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     *
     * @param args Argumentos de línea de comandos pasados a la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(AppointmentServiceApplication.class, args);
    }

}
