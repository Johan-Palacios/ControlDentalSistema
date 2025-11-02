package com.sistema.controldental.security.infraestructure.rest.dtos.register;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record UserRegisterRequest(
        @NotBlank
        String nombre,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String password,
        String imagen,
        @NotBlank
        @NotEmpty
        String estado,
        @NotBlank
        @NotEmpty
        String rol
) {
}
