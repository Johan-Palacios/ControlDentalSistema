package com.sistema.controldental.odontologos.exceptions;

import com.sistema.controldental.shared.exception.UseCaseException;

public class DuplicatedNoColegiadoException extends UseCaseException {
    public DuplicatedNoColegiadoException(int number) {
        super("exception.noColegiado.odontologo.duplicado", number);
    }
}