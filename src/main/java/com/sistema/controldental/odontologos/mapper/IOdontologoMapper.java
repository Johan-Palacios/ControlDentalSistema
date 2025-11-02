package com.sistema.controldental.odontologos.mapper;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.OdontologoCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoResponse;
import com.sistema.controldental.security.domain.model.User;

public interface IOdontologoMapper {
        Odontologo fromEntity(OdontologoEntity entity);
        OdontologoEntity toEntity(Odontologo odontologo);
        User OdontologoCreateToUser(OdontologoCreateRequest request);
        Odontologo CreateRequestToOdontologo(OdontologoCreateRequest request);
        OdontologoResponse toResponse(Odontologo odontologo);
}
