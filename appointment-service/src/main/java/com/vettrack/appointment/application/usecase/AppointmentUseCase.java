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

@Service
@RequiredArgsConstructor
public class AppointmentUseCase {

    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final VeterinarianRepository veterinarianRepository;
    private final VetAvailabilityPort vetAvailabilityPort;

    @Transactional
    public Appointment requestAppointment(Appointment appointment) {
        // Validations
        if (appointment.getPet() == null || appointment.getPet().getId() == null) {
            throw new IllegalArgumentException("Pet is required");
        }
        if (appointment.getVeterinarian() == null || appointment.getVeterinarian().getId() == null) {
            throw new IllegalArgumentException("Veterinarian is required");
        }

        petRepository.findById(appointment.getPet().getId()).ifPresent(pet -> {
            if (pet.getStatus() != PetStatus.ACTIVA) {
                throw new IllegalStateException("Pet is not active");
            }
        });

        veterinarianRepository.findById(appointment.getVeterinarian().getId())
                .orElseThrow(() -> new IllegalArgumentException("Veterinarian not found"));

        boolean isAvailable = vetAvailabilityPort.isVetAvailable(
                appointment.getVeterinarian().getId(),
                appointment.getDate(),
                appointment.getTime()
        );

        if (isAvailable) {
            appointment.setStatus(AppointmentStatus.CONFIRMADA);
        } else {
            appointment.setStatus(AppointmentStatus.RECHAZADA);
        }

        return appointmentRepository.save(appointment);
    }
}
