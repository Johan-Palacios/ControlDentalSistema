package com.sistema.controldental.odontologos.mapper;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.EspecialidadCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;

public class EspecialidadOdontologoMapper {
    public static EspecialidadOdontologo fromEntity(EspecialidadOdontologoEntity entity) {
        return EspecialidadOdontologo.builder()
                .id(entity.getId().toString())
                .nombre(entity.getNombre())
                .build();
    }

    public static EspecialidadOdontologoEntity toEntity(EspecialidadOdontologo especialidad) {
        return EspecialidadOdontologoEntity.builder()
                .nombre(especialidad.getNombre())
                .build();
    }

    public static EspecialidadOdontologo especialidadRequestToDomain(EspecialidadCreateRequest especialidad) {
        return EspecialidadOdontologo.builder()
                .nombre(especialidad.especialidad())
                .build();
    }

    public static EspecialidadResponse toEspecialidadResponse(EspecialidadOdontologo especialidad) {
        return EspecialidadResponse.builder()
                .id(especialidad.getId())
                .nombre(especialidad.getNombre())
                .build();
    }

    public static EspecialidadResponse fromInfrastructureToResponse(EspecialidadOdontologoEntity especialidad) {
        return EspecialidadResponse.builder()
                .id(especialidad.getId().toString())
                .nombre(especialidad.getNombre())
                .build();
    }
}
