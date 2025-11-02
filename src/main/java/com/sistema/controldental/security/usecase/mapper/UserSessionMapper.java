package com.sistema.controldental.security.usecase.mapper;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.rest.dtos.UserSession;


public class UserSessionMapper {
    public static UserSession userToUserSession(User user) {
        return UserSession.builder()
                .email(user.getEmail())
                .rol(user.getRol().getAuthority())
                .imagen(user.getImagen())
                .nombre(user.getNombre())
                .id(user.getId())
                .build();

    }

}
