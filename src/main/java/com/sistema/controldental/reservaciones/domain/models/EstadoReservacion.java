package com.sistema.controldental.reservaciones.domain.models;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class EstadoReservacion {
    private String id;
    @NotBlank
    private String nombre;
}
