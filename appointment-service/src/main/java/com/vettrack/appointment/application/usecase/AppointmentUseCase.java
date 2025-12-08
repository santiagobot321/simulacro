package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.model.AppointmentStatus;
import com.vettrack.appointment.domain.model.PetStatus;
import com.vettrack.appointment.domain.port.VetAvailabilityPort;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import com.vettrack.appointment.domain.repository.PetRepository;
import com.vettrack.appointment.domain.repository.VeterinarianRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de Uso (Application Service) para la gestión de citas.
 * Esta clase orquesta las operaciones del dominio para cumplir con los requisitos
 * funcionales relacionados con las citas. Es parte de la capa de aplicación en la
 * Arquitectura Hexagonal, y coordina el dominio con los puertos de entrada/salida.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Service // Marca la clase como un componente de servicio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class AppointmentUseCase {

    // Puertos de salida (driven ports) que el caso de uso necesita para interactuar
    // con la persistencia y servicios externos.
    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final VeterinarianRepository veterinarianRepository;
    private final VetAvailabilityPort vetAvailabilityPort;

    /**
     * Permite a un dueño solicitar una nueva cita médica.
     * Este método implementa la lógica de negocio para la solicitud de citas,
     * incluyendo validaciones y la verificación de disponibilidad del veterinario.
     *
     * @param appointment El objeto Appointment con los detalles de la cita solicitada.
     * @return El objeto Appointment actualizado con su estado (CONFIRMADA o RECHAZADA).
     * @throws IllegalArgumentException Si los datos de entrada son inválidos (ej. mascota o veterinario no proporcionados).
     * @throws IllegalStateException Si la mascota no está activa.
     */
    @Transactional // Asegura que todas las operaciones dentro de este método se ejecuten como una única transacción.
    public Appointment requestAppointment(Appointment appointment) {
        // --- Validaciones iniciales ---
        if (appointment.getPet() == null || appointment.getPet().getId() == null) {
            throw new IllegalArgumentException("Pet is required");
        }
        if (appointment.getVeterinarian() == null || appointment.getVeterinarian().getId() == null) {
            throw new IllegalArgumentException("Veterinarian is required");
        }

        // --- Verificación de la mascota ---
        // Busca la mascota por ID y verifica su estado.
        petRepository.findById(appointment.getPet().getId()).ifPresent(pet -> {
            if (pet.getStatus() != PetStatus.ACTIVA) {
                throw new IllegalStateException("Pet is not active"); // La mascota debe estar activa para una cita.
            }
            // Asigna la mascota completa al objeto appointment para asegurar que el dominio tiene el objeto correcto.
            appointment.setPet(pet);
        });

        // --- Verificación del veterinario ---
        // Busca el veterinario por ID. Si no se encuentra, lanza una excepción.
        veterinarianRepository.findById(appointment.getVeterinarian().getId())
                .ifPresentOrElse(
                    veterinarian -> appointment.setVeterinarian(veterinarian), // Asigna el veterinario completo.
                    () -> { throw new IllegalArgumentException("Veterinarian not found"); }
                );

        // --- Verificación de disponibilidad del veterinario a través del puerto externo ---
        boolean isAvailable = vetAvailabilityPort.isVetAvailable(
                appointment.getVeterinarian().getId(),
                appointment.getDate(),
                appointment.getTime()
        );

        // --- Asignación del estado de la cita según la disponibilidad ---
        if (isAvailable) {
            appointment.setStatus(AppointmentStatus.CONFIRMADA); // Si está disponible, la cita se confirma.
        } else {
            appointment.setStatus(AppointmentStatus.RECHAZADA); // Si no está disponible, la cita se rechaza.
        }

        // --- Guarda la cita en el repositorio ---
        return appointmentRepository.save(appointment);
    }
}
