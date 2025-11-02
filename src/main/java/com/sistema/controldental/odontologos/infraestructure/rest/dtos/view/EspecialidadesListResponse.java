package com.sistema.controldental.odontologos.infraestructure.rest.dtos.view;

import lombok.Builder;

import java.util.List;

@Builder
public record EspecialidadesListResponse(
        List<EspecialidadResponse> especialidades
) {
}
