package com.sistema.controldental.recepcionista.mapper;

import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.create.RecepcionistaCreateRequest;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view.RecepcionistaResponse;
import com.sistema.controldental.security.domain.model.User;

public class RecepcionistaMapper {
    public static User toUser(RecepcionistaCreateRequest userRequest) {
        return User.builder()
                .nombre(userRequest.nombre())
                .hashPassword(userRequest.password())
                .email(userRequest.email())
                .imagen(userRequest.imagen())
                .build();
    }

    public static RecepcionistaResponse toResponse(User user) {
        return RecepcionistaResponse.builder()
                .estado(user.getEstado().getDescripcion())
                .id(user.getId())
                .nombre(user.getNombre())
                .email(user.getEmail())
                .build();

    }
}
