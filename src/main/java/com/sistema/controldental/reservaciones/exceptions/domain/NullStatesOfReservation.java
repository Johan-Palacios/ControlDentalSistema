package com.sistema.controldental.reservaciones.exceptions.domain;

import com.sistema.controldental.shared.exception.DomainException;

public class NullStatesOfReservation extends DomainException {
    public NullStatesOfReservation() {
        super("exception.reservacion.null");
    }
}