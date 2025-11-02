package com.sistema.controldental.odontologos.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class NotFindOdontologo extends UseCaseException {
    public NotFindOdontologo(String name) {
        super("exception.odontologo.notfind", name);
    }
}