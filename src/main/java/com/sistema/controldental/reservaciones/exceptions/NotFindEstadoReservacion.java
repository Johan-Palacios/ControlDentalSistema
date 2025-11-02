package com.sistema.controldental.reservaciones.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;
import com.sistema.controldental.shared.exception.UseCaseException;

public class NotFindEstadoReservacion extends InfraestructureException {
    public NotFindEstadoReservacion(String name) {
        super("exception.estado_reservacion.notfind", name);
    }
}