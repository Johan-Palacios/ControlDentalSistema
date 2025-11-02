package com.sistema.controldental.security.infraestructure.rest.dtos.login;

import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;

import java.util.List;

public record LoginResponse(
        UserSession user
) {}
