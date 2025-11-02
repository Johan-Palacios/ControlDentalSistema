package com.sistema.controldental.pacientes.domain.model;

import com.sistema.controldental.security.domain.model.User;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class Paciente {
    private String id;
    @NotBlank (message = "paciente.fechaNacimiento.notblank")
    private LocalDate fechaNacimiento;
    @NotBlank (message = "paciente.historiaMedica.notblank")
    private String historiaMedica;
    @NotBlank (message = "estadoCivil.notblank")
    private EstadoCivil estadoCivil;
    @NotBlank (message = "paciente.historiaOdontologica.notblank")
    private String historiaOdontologica;
    private User usuario;
}
