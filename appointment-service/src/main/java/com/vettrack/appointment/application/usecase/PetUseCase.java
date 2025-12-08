package com.vettrack.appointment.application.usecase;

import com.vettrack.appointment.domain.model.Pet;
import com.vettrack.appointment.domain.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de Uso (Application Service) para la gestión de mascotas.
 * Esta clase orquesta las operaciones del dominio para cumplir con los requisitos
 * funcionales relacionados con el registro de mascotas. Es parte de la capa de aplicación
 * en la Arquitectura Hexagonal.
 *
 * Utiliza Lombok para generar un constructor con los campos finales (@RequiredArgsConstructor).
 */
@Service // Marca la clase como un componente de servicio de Spring.
@RequiredArgsConstructor // Genera un constructor con los campos 'final', inyectando las dependencias.
public class PetUseCase {

    // Puerto de salida (driven port) que el caso de uso necesita para interactuar
    // con la persistencia de objetos Pet.
    private final PetRepository petRepository;

    /**
     * Registra una nueva mascota en el sistema.
     * Este método implementa la lógica de negocio para el registro de mascotas,
     * incluyendo validaciones básicas.
     *
     * @param pet El objeto Pet con los detalles de la mascota a registrar.
     * @return La mascota registrada, posiblemente con un ID generado.
     * @throws IllegalArgumentException Si los datos de entrada son inválidos (ej. documento del dueño vacío, edad no válida).
     */
    @Transactional // Asegura que todas las operaciones dentro de este método se ejecuten como una única transacción.
    public Pet registerPet(Pet pet) {
        // --- Validaciones de negocio ---
        if (pet.getOwnerDocument() == null || pet.getOwnerDocument().isBlank()) {
            throw new IllegalArgumentException("Owner document is required");
        }
        if (pet.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        // Otras validaciones de Bean Validation se manejarán a nivel de DTO/Controller.

        // Guarda la mascota en el repositorio.
        return petRepository.save(pet);
    }
}
