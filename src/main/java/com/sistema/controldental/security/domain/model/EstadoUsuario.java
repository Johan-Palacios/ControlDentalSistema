package com.sistema.controldental.security.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
public class EstadoUsuario {
    private String id;
    @NotBlank (message = "permisos.descripcion.notblank")
    private String descripcion;
}
