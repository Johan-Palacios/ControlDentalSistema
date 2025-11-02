package com.sistema.controldental.recepcionista.usecase;

import com.sistema.controldental.recepcionista.domain.Recepcionista;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.create.RecepcionistaCreateRequest;
import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view.RecepcionistaResponse;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.data.domain.Page;

public interface IRecepcionistaInteractor {
    RecepcionistaResponse save(RecepcionistaCreateRequest userRequest);
    Page<RecepcionistaResponse> findAll(int page, int size);

    RecepcionistaResponse findById(String id);
}
