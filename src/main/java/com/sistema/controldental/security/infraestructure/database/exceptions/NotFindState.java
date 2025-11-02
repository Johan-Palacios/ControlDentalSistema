package com.sistema.controldental.security.infraestructure.database.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class NotFindState extends InfraestructureException {
    public NotFindState(String name) {
        super("exception.estado.nofind", name);
    }
}
