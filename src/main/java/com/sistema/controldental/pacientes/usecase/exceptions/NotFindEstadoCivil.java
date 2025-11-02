package com.sistema.controldental.pacientes.usecase.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class NotFindEstadoCivil extends UseCaseException {
    public NotFindEstadoCivil(String name) {
        super("exception.rol.notfind", name);
    }
}