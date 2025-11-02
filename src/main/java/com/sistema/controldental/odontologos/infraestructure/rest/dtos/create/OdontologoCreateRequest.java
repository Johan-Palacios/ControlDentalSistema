package com.sistema.controldental.odontologos.infraestructure.rest.dtos.create;

import com.sistema.controldental.shared.utils.annotation.SecurePassword;
import jakarta.validation.constraints.*;

public record OdontologoCreateRequest(
        @NotNull
        @Positive
        int noColegiado,
        @NotBlank
        @NotNull
        String especialidad,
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
