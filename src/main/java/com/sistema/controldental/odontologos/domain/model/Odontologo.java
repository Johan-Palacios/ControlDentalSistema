package com.sistema.controldental.odontologos.domain.model;

import com.sistema.controldental.security.domain.model.User;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class Odontologo {
    private String id;
    @Positive(message = "odontologo.especialidad.colegiado.positive")
    private int noColegiado;
    private EspecialidadOdontologo especialidad;
    private User usuario;
}
