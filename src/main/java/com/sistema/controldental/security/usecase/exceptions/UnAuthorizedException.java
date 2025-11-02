package com.sistema.controldental.security.usecase.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class UnAuthorizedException extends UseCaseException {
    public UnAuthorizedException(String name) {
        super("exception.estado.nofind", name);
    }
}