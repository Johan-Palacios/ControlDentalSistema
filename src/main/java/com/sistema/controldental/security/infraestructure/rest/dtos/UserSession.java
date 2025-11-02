package com.sistema.controldental.security.infraestructure.rest.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;


@Builder
public record UserSession (
    @NotBlank
    String id,
    @NotBlank
    String nombre,
    @NotBlank
    String email,
    @NotBlank
    String imagen,
    @NotBlank
    String rol
    //@NotBlank
    //@NotEmpty
    //List<String>permisos
) {}