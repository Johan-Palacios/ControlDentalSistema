package com.sistema.controldental.security.usecase.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class NotFindRole extends UseCaseException {
    public NotFindRole(String name) {
        super("exception.rol.notfind", name);
    }
}