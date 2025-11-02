package com.sistema.controldental.reservaciones.exceptions.domain;

import com.sistema.controldental.shared.exception.DomainException;

public class WrongDateStartAndEnd extends DomainException {
    public WrongDateStartAndEnd() {
        super("exception.fecha.error");
    }
}