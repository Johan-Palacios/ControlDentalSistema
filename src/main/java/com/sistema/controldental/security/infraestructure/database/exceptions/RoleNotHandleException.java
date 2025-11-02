package com.sistema.controldental.security.infraestructure.database.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class RoleNotHandleException extends InfraestructureException {
    public RoleNotHandleException(String name) {
        super("exception.user.save");
    }
}
