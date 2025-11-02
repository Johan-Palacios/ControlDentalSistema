package com.sistema.controldental.odontologos.infraestructure.rest.dtos.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EspecialidadCreateRequest(
        @NotNull (message = "especialidad.notnull")
        @NotBlank (message = "especialidad.notblank")
        String especialidad
) {
}
