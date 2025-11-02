package com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view;

import lombok.Builder;

import java.util.List;

@Builder
public record EstadoReservacionesResponseList(
        List<EstadoReservacionResponse> estadoReservaciones
)  {
}
