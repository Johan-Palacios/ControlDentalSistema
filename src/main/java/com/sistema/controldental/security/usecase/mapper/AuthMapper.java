package com.sistema.controldental.security.usecase.mapper;

import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.rest.dtos.login.LoginRequest;
import com.sistema.controldental.security.infraestructure.rest.dtos.register.UserRegisterRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

public class AuthMapper {

    public static User fromDto(final UserRegisterRequest createUserDto) {
        return User.builder()
                .email(createUserDto.email())
                .nombre(createUserDto.nombre())
                .hashPassword(createUserDto.password())
                .imagen(createUserDto.imagen())
                .build();
    }

    public static Authentication fromDto(final LoginRequest loginRequestDTO) {
        return new UsernamePasswordAuthenticationToken(loginRequestDTO.email(), loginRequestDTO.password());
    }

    //public static LoginResponse toDto(final User user) {
     //   return new LoginResponse().user(user);
    //}
}
