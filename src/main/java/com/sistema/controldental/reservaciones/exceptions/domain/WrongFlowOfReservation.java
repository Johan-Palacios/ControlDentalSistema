package com.sistema.controldental.reservaciones.exceptions.domain;

import com.sistema.controldental.shared.exception.DomainException;

public class WrongFlowOfReservation extends DomainException {
    public WrongFlowOfReservation() {
        super("exception.reservacion.wrong.flow");
    }
}