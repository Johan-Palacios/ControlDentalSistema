package com.sistema.controldental.security.usecase.token;

import org.springframework.security.core.Authentication;

public interface ITokenInteractor {
    String generateToken(Authentication authentication);
    String getUserFromToken(String token);
    boolean validateToken(String token);
}
