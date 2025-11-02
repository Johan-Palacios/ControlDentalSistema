package com.sistema.controldental.odontologos.infraestructure.rest.dtos.view;

import lombok.Builder;

@Builder
public record StatsOdontologosResponse(
        int noEspecialidades,
        int noOdontologos
) {
}
