package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de Uso (Application Service) para la gestión de diagnósticos.
 * Esta clase orquesta las operaciones del dominio para cumplir con los requisitos
 * funcionales relacionados con la adición de diagnósticos a las citas. Es parte de la
 * capa de aplicación en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Service // Marca la clase como un componente de servicio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class DiagnosisUseCase {

    // Puerto de salida (driven port) que el caso de uso necesita para interactuar
    // con la persistencia de objetos Appointment.
    private final AppointmentRepository appointmentRepository;

    /**
     * Añade un diagnóstico a una cita médica existente.
     * Este método implementa la lógica de negocio para asociar un diagnóstico a una cita.
     *
     * @param appointmentId El ID de la cita a la que se le añadirá el diagnóstico.
     * @param diagnosis El objeto Diagnosis con los detalles del diagnóstico.
     * @return La cita actualizada con el diagnóstico asociado.
     * @throws IllegalArgumentException Si la cita no se encuentra.
     */
    @Transactional // Asegura que todas las operaciones dentro de este método se ejecuten como una única transacción.
    public Appointment addDiagnosisToAppointment(Long appointmentId, Diagnosis diagnosis) {
        // Busca la cita por ID. Si no se encuentra, lanza una excepción.
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        // Asocia el diagnóstico a la cita.
        appointment.setDiagnosis(diagnosis);

        // Guarda la cita actualizada en el repositorio.
        return appointmentRepository.save(appointment);
    }
}
