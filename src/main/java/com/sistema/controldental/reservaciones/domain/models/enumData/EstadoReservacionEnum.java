package com.sistema.controldental.reservaciones.domain.models.enumData;

import lombok.Getter;

@Getter
public enum EstadoReservacionEnum {
    PENDIENTE("PENDIENTE"),
    CONFIRMADA("CONFIRMADA"),
    REPROGRAMADA("REPROGRAMADA"),
    EN_CURSO("EN_CURSO"),
    COMPLETADA("COMPLETADA"),
    CANCELADA("CANCELADA"),
    NO_ASISTIO("NO_ASISTIO");

    private final String value;

    EstadoReservacionEnum(String value) {
        this.value = value;
    }
}
