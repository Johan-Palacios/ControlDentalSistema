package com.sistema.controldental.odontologos.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class NotFindEspecialidadOdontologo extends UseCaseException {
    public NotFindEspecialidadOdontologo(String name) {
        super("exception.especialidad.odontologo.notfind", name);
    }
}