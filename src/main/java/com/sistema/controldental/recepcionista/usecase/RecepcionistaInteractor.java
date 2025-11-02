package com.sistema.controldental.recepcionista.usecase;

import com.sistema.controldental.recepcionista.domain.Recepcionista;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.create.RecepcionistaCreateRequest;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view.RecepcionistaResponse;
import com.sistema.controldental.recepcionista.mapper.RecepcionistaMapper;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import com.sistema.controldental.security.domain.model.enumValidator.RolesEnum;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class RecepcionistaInteractor implements IRecepcionistaInteractor{
    private final IUserInteractor userInteractor;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public RecepcionistaResponse save(RecepcionistaCreateRequest user) {
        User userRecepcionista = RecepcionistaMapper.toUser(user);
        return RecepcionistaMapper
                .toResponse(userInteractor
                        .saveUser(
                        userRecepcionista,
                        EstadosEnum.ACTIVO.getValue(),
                        RolesEnum.RECEPCIONISTA.getValue()));
    }

    @Override
    public Page<RecepcionistaResponse> findAll(int page, int size) {
        return userInteractor
                .findAllUserByRol(RolesEnum.RECEPCIONISTA.getValue(), page, size)
                .map(RecepcionistaMapper::toResponse);
    }

    @Override
    public RecepcionistaResponse findById(String id) {
        return RecepcionistaMapper.toResponse(userInteractor.findUserByIdAndRole(id, RolesEnum.RECEPCIONISTA.getValue()));
    }
}
