package com.sistema.controldental.security.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Permisos {
    @NotBlank
    @NotNull
    private String id;
    @NotNull
    @NotBlank (message = "{permisos.nombre.notblank}")
    private String nombre;
    @NotNull
    @NotBlank (message = "{permisos.descripcion.notblank}")
    private String descripcion;
}
