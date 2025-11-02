package com.sistema.controldental.odontologos.domain.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class EspecialidadOdontologo {
    private String id;
    @NotBlank(message = "odontologo.especialidad.notblank")
    private String nombre;
}
