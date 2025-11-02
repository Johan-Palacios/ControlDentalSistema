package com.sistema.controldental.odontologos.infraestructure.rest.dtos.view;

import lombok.Builder;

@Builder
public record OdontologoResponse(
        String id,
        String nombre,
        String imagen,
        EspecialidadResponse especialidadResponse,
        int noColegiado
    ) {
}
