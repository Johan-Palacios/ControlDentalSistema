package com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view;

import lombok.Builder;

@Builder
public record EstadoReservacionResponse (
        String id,
        String nombreEstado
) {
}
