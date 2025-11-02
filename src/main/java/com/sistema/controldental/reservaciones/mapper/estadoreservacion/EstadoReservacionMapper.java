package com.sistema.controldental.reservaciones.mapper.estadoreservacion;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.enumData.EstadoReservacionEnum;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.EstadoReservacionResponse;
import org.springframework.stereotype.Component;

@Component
public class EstadoReservacionMapper {
    public static EstadoReservacion fromInfrastructure(EstadoReservacionEntity estadoReservacionEntity) {
        return EstadoReservacion.builder()
                .id(estadoReservacionEntity.getId().toString())
                .nombre(estadoReservacionEntity.getNombre())
                .build();
    }

    public static EstadoReservacionEntity toEntity(EstadoReservacion estadoReservacion) {
        return EstadoReservacionEntity.builder()
                .nombre(estadoReservacion.getNombre())
                .build();
    }
    public static EstadoReservacionResponse toResponse(EstadoReservacion estadoReservacion) {
        return EstadoReservacionResponse.builder()
                .id(estadoReservacion.getId())
                .nombreEstado(estadoReservacion.getNombre())
                .build();
    }

    public static EstadoReservacion fromEnum(EstadoReservacionEnum estadoReservacionEnum) {
        return EstadoReservacion.builder()
                .nombre(estadoReservacionEnum.getValue())
                .build();
    }
}
