package com.sistema.controldental.security.usecase.authenticator;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;
import com.sistema.controldental.security.infraestructure.rest.dtos.login.LoginRequest;
import com.sistema.controldental.security.infraestructure.rest.dtos.register.UserRegisterRequest;

import java.util.UUID;

public interface IAuthenticationInteractor {
    String login(LoginRequest loginRequestDTO);
    boolean validateToken(String token);
    String getUserFromToken(String token);
    UserSession getUserSessionFromToken(String token);
    void createUser(UserRegisterRequest createUserDto);
    User getUser(UUID id);
}
