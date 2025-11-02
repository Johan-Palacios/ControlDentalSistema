package com.sistema.controldental.security.domain.model.enumValidator;

import lombok.Getter;

@Getter
public enum EstadosEnum {
    ACTIVO("ACTIVO"),
    INACTIVO("INACTIVO"),
    ARCHIVADO("ARCHIVADO"),
    BLOQUEADO("BLOQUEADO"),
    PENDIENTE("PENDIENTE"),
    EXPIRADO("EXPIRADO"),
    CREDENCIALES_EXPIRADAS("CREDENCIALES_EXPIRADAS");
    private final String value;
    EstadosEnum(String value) {
        this.value = value;
    }
}
