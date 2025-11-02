package com.sistema.controldental.reservaciones.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class NotFindReservacion extends InfraestructureException {
    public NotFindReservacion(String name) {
            super("exception.reservacion.notfind", name);
    }
}