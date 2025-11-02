package com.sistema.controldental.security.domain.model.enumValidator;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;

@Getter
public enum RolesEnum  implements GrantedAuthority {
    ADMIN("ADMIN"),
    PACIENTE("PACIENTE"),
    ODONTOLOGO("ODONTOLOGO"),
    RECEPCIONISTA("RECEPCIONISTA");
    private final String value;
    RolesEnum(String value) {
        this.value = value;
    }

    @Override
    public String getAuthority() {
        return value;
    }
}
