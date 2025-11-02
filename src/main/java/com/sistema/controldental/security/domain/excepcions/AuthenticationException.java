package com.sistema.controldental.security.domain.excepcions;

public class AuthenticationException extends RuntimeException {
    public AuthenticationException(String credencialesInvalidas) {
        super(credencialesInvalidas);
    }
}
