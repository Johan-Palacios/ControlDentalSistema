package com.sistema.controldental.odontologos.domain.repository;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadesListResponse;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoListResponse;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface IOdontologoRepositoryPort {
    Optional<Odontologo> findByEmail(String email);
    Odontologo save(OdontologoEntity odontologoEntity);

    boolean existNoColegiado(int number);

    Page<OdontologoResponse> getOdontologos(int page, int size, OdontologoFilter filter);

    Optional<OdontologoResponse> getOdontologo(String id);

    long count();

    boolean existOdontologoById(String id);

    Odontologo getById(String id);

    OdontologoEntity getReferenceById(String id);

    List<Odontologo> getOdontologoByEspecialidadId(String id);

    List<Odontologo> getListOdontologos();
}
