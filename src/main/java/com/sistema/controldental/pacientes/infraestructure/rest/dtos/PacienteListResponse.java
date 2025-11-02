package com.sistema.controldental.pacientes.infraestructure.rest.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record PacienteListResponse(
        List<PacienteResponse> pacientes
) {
}
