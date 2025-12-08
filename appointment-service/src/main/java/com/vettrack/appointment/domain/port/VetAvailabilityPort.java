package com.vettrack.appointment.domain.port;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Interfaz de puerto de salida (driven port) para el servicio externo de disponibilidad de veterinarios.
 * Esta interfaz define el contrato que el dominio espera de un servicio que pueda
 * verificar la disponibilidad de un veterinario.
 *
 * En la Arquitectura Hexagonal, el dominio no sabe ni le importa cómo se implementa
 * este servicio (si es una llamada REST, una cola de mensajes, etc.). Solo define
 * la funcionalidad que necesita. La implementación concreta (el adaptador) se encuentra
 * en la capa de infraestructura.
 */
public interface VetAvailabilityPort {
    /**
     * Verifica si un veterinario específico está disponible en una fecha y hora dadas.
     *
     * @param vetId El ID del veterinario a consultar.
     * @param date La fecha para la cual se consulta la disponibilidad.
     * @param time La hora para la cual se consulta la disponibilidad.
     * @return `true` si el veterinario está disponible, `false` en caso contrario.
     */
    boolean isVetAvailable(Long vetId, LocalDate date, LocalTime time);
}
