package com.sistema.controldental.security.infraestructure.database.mapper;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public static User userEntityToUser(UserEntity userEntity) {
        return User.builder()
                .id(userEntity.getId().toString())
                .email(userEntity.getEmail())
                .rol(RolesMapper.roleEntityToRole(userEntity.getRol()))
                .estado(EstadoUsuarioMapper.estadoUsuarioEntityToEstadoUsuario(userEntity.getEstado()))
                .hashPassword(userEntity.getHashPassword())
                .imagen(userEntity.getImagen())
                .nombre(userEntity.getNombre())
                .build();
    }

    public static UserEntity userToUserEntity(User user) {
        return UserEntity.builder()
                .email(user.getEmail())
                .rol(RolesMapper.roleToRoleEntity(user.getRol()))
                .estado(EstadoUsuarioMapper.estadoUsuarioToEntity(user.getEstado()))
                .hashPassword(user.getHashPassword())
                .imagen(user.getImagen())
                .nombre(user.getNombre())
                .build();
    }


}
