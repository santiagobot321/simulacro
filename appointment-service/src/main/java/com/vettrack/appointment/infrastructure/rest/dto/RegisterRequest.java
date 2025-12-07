package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}
