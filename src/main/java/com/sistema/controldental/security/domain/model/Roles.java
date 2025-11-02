package com.sistema.controldental.security.domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Roles implements GrantedAuthority {
    private String id;
    @NotBlank (message = "{roles.nombre.notblank}")
    @NotNull
    private String nombre;
    @NotBlank (message = "{roles.descripcion.notblank}")
    @NotNull
    private String descripcion;

    @Override
    public String getAuthority() {
        return "ROLE_" + nombre;
    }
}
