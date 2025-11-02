package com.sistema.controldental.security.infraestructure.rest.dtos.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Email (message = "{loginRequest.email}")
        @NotBlank(message = "{loginRequest.email}")
        String email,
        @NotBlank(message = "{loginRequest.password}")
        String password
) {}
