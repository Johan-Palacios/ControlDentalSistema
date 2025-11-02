package com.sistema.controldental.pacientes.infraestructure.rest.dtos;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Builder
public record PacienteResponse (
    String id,
    @NotBlank(message = "paciente.fechaNacimiento.notblank")
    LocalDate fechaNacimiento,
    @NotBlank (message = "paciente.historiaMedica.notblank")
    String historiaMedica,
    @NotBlank (message = "estadoCivil.notblank")
    EstadoCivil estadoCivil,
    @NotBlank (message = "paciente.historiaOdontologica.notblank")
    String historiaOdontologica,
    UserSession usuario
) {}