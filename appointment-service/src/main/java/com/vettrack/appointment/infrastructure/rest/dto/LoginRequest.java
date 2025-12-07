package com.vettrack.appointment.infrastructure.rest.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
