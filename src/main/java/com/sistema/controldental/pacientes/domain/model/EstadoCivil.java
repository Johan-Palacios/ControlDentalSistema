package com.sistema.controldental.pacientes.domain.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EstadoCivil {
    private String id;
    @NotBlank (message = "estadoCivil.nombre.notblank")
    private String nombre;
}
