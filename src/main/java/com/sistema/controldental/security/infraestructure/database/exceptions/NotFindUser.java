package com.sistema.controldental.security.infraestructure.database.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class NotFindUser extends InfraestructureException {
    public NotFindUser(String name) {
        super("exception.user.notfind", name);
    }
}
