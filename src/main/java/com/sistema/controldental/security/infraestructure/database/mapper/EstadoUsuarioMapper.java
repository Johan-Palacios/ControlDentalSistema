package com.sistema.controldental.security.infraestructure.database.mapper;

import com.sistema.controldental.security.domain.model.EstadoUsuario;
import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.EstadoUsuarioEntity;

import java.util.Arrays;
import java.util.UUID;

public class EstadoUsuarioMapper {

    public static EstadosEnum fromValue(String value) throws IllegalArgumentException {
        return Arrays.stream(EstadosEnum.values())
                .filter(r -> r.getValue().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Rol no válido: " + value));
    }

    public static EstadosEnum fromEstadoUsuarioToEstadoEnum(EstadoUsuario estadoUsuario) {
        return switch (estadoUsuario.getDescripcion()) {
            case "ACTIVO"    -> EstadosEnum.ACTIVO;
            case "INACTIVO"  -> EstadosEnum.INACTIVO;
            case "ARCHIVADO" -> EstadosEnum.ARCHIVADO;
            case "BLOQUEADO" -> EstadosEnum.BLOQUEADO;
            case "PENDIENTE" -> EstadosEnum.PENDIENTE;
            case "EXPIRADO"  -> EstadosEnum.EXPIRADO;
            default -> throw new IllegalArgumentException("Estado desconocido: " + estadoUsuario.getDescripcion());
        };
    }

    public static EstadoUsuarioEntity estadoUsuarioEnumToEntity(EstadosEnum estadosEnum) {
        EstadoUsuarioEntity entity = new EstadoUsuarioEntity();
        entity.setDescripcion(estadosEnum.name());
        return entity;
    }

    public static EstadoUsuarioEntity estadoUsuarioToEntity(EstadoUsuario estadoUsuario) {
        return EstadoUsuarioEntity.builder()
                .id(UUID.fromString(estadoUsuario.getId()))
                .descripcion(estadoUsuario.getDescripcion())
                .build();
    }

    public static EstadoUsuario estadoUsuarioEntityToEstadoUsuario(EstadoUsuarioEntity estadoUsuarioEntity) {
        return EstadoUsuario.builder()
                .id(estadoUsuarioEntity.getId().toString())
                .descripcion(estadoUsuarioEntity.getDescripcion())
                .build();
    }
}
