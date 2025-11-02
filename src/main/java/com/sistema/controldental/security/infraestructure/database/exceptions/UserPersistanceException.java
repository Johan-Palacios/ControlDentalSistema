package com.sistema.controldental.security.infraestructure.database.exceptions;

import com.sistema.controldental.shared.exception.InfraestructureException;

public class UserPersistanceException extends InfraestructureException {
    public UserPersistanceException(String name) {
        super("exception.user.save");
    }
}
