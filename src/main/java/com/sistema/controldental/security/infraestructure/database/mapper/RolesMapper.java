package com.sistema.controldental.security.infraestructure.database.mapper;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.model.enumValidator.RolesEnum;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;

import java.util.UUID;

public class RolesMapper {
    public static RolesEntity roleEnumToEntity(RolesEnum roleEnum) {
        RolesEntity entity = new RolesEntity();
        entity.setNombre(roleEnum.name());
        return entity;
    }

    public static Roles roleEntityToRole(RolesEntity roleEntity) {
        return Roles.builder()
                .nombre(roleEntity.getNombre())
                .id(roleEntity.getId().toString())
                .descripcion(roleEntity.getDescripcion())
                .build();
    }

    public static RolesEntity roleToRoleEntity(Roles role) {
        RolesEntity entity = new RolesEntity();
        entity.setId(entity.getId());
        entity.setNombre(role.getNombre());
        entity.setDescripcion(role.getDescripcion());
        return entity;
    }

    public static RolesEnum fromValue(String value) {
        return switch (value) {
            case "ADMIN" -> RolesEnum.ADMIN;
            case "PACIENTE" -> RolesEnum.PACIENTE;
            case "ODONTOLOGO"  -> RolesEnum.ODONTOLOGO;
            case "RECEPCIONISTA" -> RolesEnum.RECEPCIONISTA;
            default -> throw new IllegalArgumentException("Rol desconocido: " + value);
        };
    }
}
