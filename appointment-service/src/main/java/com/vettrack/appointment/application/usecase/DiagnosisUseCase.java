package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.model.Diagnosis;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DiagnosisUseCase {

    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment addDiagnosisToAppointment(Long appointmentId, Diagnosis diagnosis) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        appointment.setDiagnosis(diagnosis);
        return appointmentRepository.save(appointment);
    }
}
