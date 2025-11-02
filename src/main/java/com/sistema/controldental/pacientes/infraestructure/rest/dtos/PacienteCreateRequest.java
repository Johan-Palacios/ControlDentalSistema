package com.sistema.controldental.pacientes.infraestructure.rest.dtos;

import com.sistema.controldental.shared.utils.annotation.SecurePassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Builder;

import java.time.LocalDate;

public record PacienteCreateRequest(
        @NotNull (message = "paciente.fechaNacimiento.notnull")
        @Past (message = "paciente.fechaNacimiento.past")
        LocalDate fechaNacimiento,
        @NotBlank (message = "paciente.historiaMedica.notblank")
        String historiaMedica,
        @NotBlank (message = "estadoCivil.nombre.notblank")
        @NotNull (message = "estadoCivil.nombre.notnull")
        String estadoCivil,
        @NotBlank (message = "paciente.historiaOdontologica.notblank")
        @NotNull (message = "paciente.historiaOdontologica.notnull")
        String historiaOdontologica,
        @NotNull
        @NotBlank
        String nombre,
        @NotNull
        @NotBlank
        @Email (message = "loginRequest.email")
        String email,
        @NotBlank
        @NotNull
        @SecurePassword
        String password,
        String imagen
) {
}
