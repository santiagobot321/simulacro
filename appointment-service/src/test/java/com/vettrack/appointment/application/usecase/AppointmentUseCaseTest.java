package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Appointment;
import com.vettrack.appointment.domain.model.AppointmentStatus;
import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.domain.model.PetStatus;
import com.vettrack.appointment.domain.model.Veterinarian;
import com.vettrack.appointment.domain.port.VetAvailabilityPort;
import com.vettrack.appointment.domain.repository.AppointmentRepository;
import com.vettrack.appointment.domain.repository.PetRepository;
import com.vettrack.appointment.domain.repository.VeterinarianRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AppointmentUseCaseTest {

    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private PetRepository petRepository;
    @Mock
    private VeterinarianRepository veterinarianRepository;
    @Mock
    private VetAvailabilityPort vetAvailabilityPort;

    @InjectMocks
    private AppointmentUseCase appointmentUseCase;

    @Test
    void requestAppointment_whenVetIsAvailable_shouldConfirmAppointment() {
        // Given
        Pet pet = Pet.builder().id(1L).status(PetStatus.ACTIVA).build();
        Veterinarian vet = Veterinarian.builder().id(1L).build();
        Appointment appointment = Appointment.builder()
                .pet(pet)
                .veterinarian(vet)
                .date(LocalDate.now())
                .time(LocalTime.now())
                .build();

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(vet));
        when(vetAvailabilityPort.isVetAvailable(any(), any(), any())).thenReturn(true);
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Appointment result = appointmentUseCase.requestAppointment(appointment);

        // Then
        assertEquals(AppointmentStatus.CONFIRMADA, result.getStatus());
    }

    @Test
    void requestAppointment_whenVetIsNotAvailable_shouldRejectAppointment() {
        // Given
        Pet pet = Pet.builder().id(1L).status(PetStatus.ACTIVA).build();
        Veterinarian vet = Veterinarian.builder().id(1L).build();
        Appointment appointment = Appointment.builder()
                .pet(pet)
                .veterinarian(vet)
                .date(LocalDate.now())
                .time(LocalTime.now())
                .build();

        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(vet));
        when(vetAvailabilityPort.isVetAvailable(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Appointment result = appointmentUseCase.requestAppointment(appointment);

        // Then
        assertEquals(AppointmentStatus.RECHAZADA, result.getStatus());
    }
}
