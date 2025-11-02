package com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.Builder;

@Builder
public record OdontologoFilter(
        String nombre,
        String especialidad,
        @Email (message = "user.email.validation")
        String email
) { }