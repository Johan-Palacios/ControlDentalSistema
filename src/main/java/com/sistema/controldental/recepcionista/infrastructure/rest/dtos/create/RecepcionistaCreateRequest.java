package com.sistema.controldental.recepcionista.infrastructure.rest.dtos.create;

import com.sistema.controldental.shared.utils.annotation.SecurePassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RecepcionistaCreateRequest(
        @NotNull
        @NotBlank
        String nombre,
        @NotNull
        @NotBlank
        @Email(message = "loginRequest.email")
        String email,
        @NotBlank
        @NotNull
        @SecurePassword
        String password,
        String imagen
) {
}
