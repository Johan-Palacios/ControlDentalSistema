package com.sistema.controldental.pacientes.domain.repository;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;

import java.util.Optional;

public interface IEstadoCivilPort {
    Optional<EstadoCivil> getEstadoCivilPorId(String id);
    Optional<EstadoCivil> getEstadoCivilPorNombre(String nombre);
    EstadoCivil save(EstadoCivil estadoCivil);
    long count();
    EstadoCivilEntity getReferenceById(String id);
}
