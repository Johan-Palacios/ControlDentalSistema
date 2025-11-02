package com.sistema.controldental.odontologos.usecase.odontologo;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.OdontologoCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.*;
import org.springframework.data.domain.Page;

public interface IOdontologoInteractor {
    Odontologo save(OdontologoCreateRequest odontologo);
    Odontologo getById(String id);
    OdontologoEntity getReferenceById(String id);
    Odontologo getByEmail(String email);
    boolean existNoColegiado(int number);
    boolean existOdontologoById(String id);

    Page<OdontologoResponse> getOdontologos(int page, int size, OdontologoFilter filter);

    OdontologoResponse getByIdToResponse(String id);

    StatsOdontologosResponse getStats();

    OdontologoListResponse getListOdontologosByEspecialidad(String id);

    OdontologoListResponse getListOdontologos();
}
