package com.sistema.controldental.reservaciones.exceptions.domain;

import com.sistema.controldental.shared.exception.DomainException;

public class OcuppiedReservation extends DomainException {
    public OcuppiedReservation() {
        super("exception.reservacion.ocupada.error");
    }
}