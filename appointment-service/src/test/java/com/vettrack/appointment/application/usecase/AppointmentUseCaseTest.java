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

/**
 * Clase de pruebas unitarias para `AppointmentUseCase`.
 * Utiliza JUnit 5 y Mockito para probar la lógica de negocio del caso de uso
 * de forma aislada, mockeando sus dependencias.
 */
@ExtendWith(MockitoExtension.class) // Habilita la integración de Mockito con JUnit 5.
class AppointmentUseCaseTest {

    // Mocks de las dependencias del AppointmentUseCase.
    // @Mock crea una instancia mock de la interfaz o clase.
    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private PetRepository petRepository;
    @Mock
    private VeterinarianRepository veterinarianRepository;
    @Mock
    private VetAvailabilityPort vetAvailabilityPort;

    // Inyecta los mocks en la instancia real de AppointmentUseCase.
    // @InjectMocks crea una instancia de la clase real e inyecta los mocks marcados con @Mock.
    @InjectMocks
    private AppointmentUseCase appointmentUseCase;

    /**
     * Prueba el escenario donde el veterinario está disponible y la cita debe ser confirmada.
     */
    @Test // Marca el método como un método de prueba.
    void requestAppointment_whenVetIsAvailable_shouldConfirmAppointment() {
        // --- Given (Dado) ---
        // Prepara los objetos de dominio necesarios para la prueba.
        Pet pet = Pet.builder().id(1L).status(PetStatus.ACTIVA).build();
        Veterinarian vet = Veterinarian.builder().id(1L).build();
        Appointment appointment = Appointment.builder()
                .pet(pet)
                .veterinarian(vet)
                .date(LocalDate.now())
                .time(LocalTime.now())
                .build();

        // Configura el comportamiento de los mocks.
        // Cuando se llama a findById en petRepository con 1L, devuelve un Optional con la mascota.
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        // Cuando se llama a findById en veterinarianRepository con 1L, devuelve un Optional con el veterinario.
        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(vet));
        // Cuando se llama a isVetAvailable en vetAvailabilityPort con cualquier argumento, devuelve true.
        when(vetAvailabilityPort.isVetAvailable(any(), any(), any())).thenReturn(true);
        // Cuando se llama a save en appointmentRepository, devuelve el mismo objeto que se le pasó.
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // --- When (Cuando) ---
        // Ejecuta el método que se está probando.
        Appointment result = appointmentUseCase.requestAppointment(appointment);

        // --- Then (Entonces) ---
        // Verifica que el resultado sea el esperado.
        assertEquals(AppointmentStatus.CONFIRMADA, result.getStatus()); // La cita debe estar CONFIRMADA.
    }

    /**
     * Prueba el escenario donde el veterinario NO está disponible y la cita debe ser rechazada.
     */
    @Test // Marca el método como un método de prueba.
    void requestAppointment_whenVetIsNotAvailable_shouldRejectAppointment() {
        // --- Given (Dado) ---
        // Prepara los objetos de dominio necesarios para la prueba.
        Pet pet = Pet.builder().id(1L).status(PetStatus.ACTIVA).build();
        Veterinarian vet = Veterinarian.builder().id(1L).build();
        Appointment appointment = Appointment.builder()
                .pet(pet)
                .veterinarian(vet)
                .date(LocalDate.now())
                .time(LocalTime.now())
                .build();

        // Configura el comportamiento de los mocks.
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        when(veterinarianRepository.findById(1L)).thenReturn(Optional.of(vet));
        // Cuando se llama a isVetAvailable, devuelve false (no disponible).
        when(vetAvailabilityPort.isVetAvailable(any(), any(), any())).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // --- When (Cuando) ---
        // Ejecuta el método que se está probando.
        Appointment result = appointmentUseCase.requestAppointment(appointment);

        // --- Then (Entonces) ---
        // Verifica que el resultado sea el esperado.
        assertEquals(AppointmentStatus.RECHAZADA, result.getStatus()); // La cita debe estar RECHAZADA.
    }
}
