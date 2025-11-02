package com.sistema.controldental.security.domain.excepcions;

public class TokenException extends RuntimeException {
    public TokenException(String message) {
        super(message);
    }
}
