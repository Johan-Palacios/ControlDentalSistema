package com.sistema.controldental.pacientes.usecase.estadocivil;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;

import java.util.Optional;

public interface IEstadoCivilInteractor {
    Optional<EstadoCivil> getEstadoCivilById(String id);
    Optional<EstadoCivil> getEstadoCivilByName(String name);
    EstadoCivil save(EstadoCivil estadoCivil);
    long count();
    EstadoCivilEntity getReferenceById(String id);
}
