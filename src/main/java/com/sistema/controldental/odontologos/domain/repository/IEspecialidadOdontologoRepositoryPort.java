package com.sistema.controldental.odontologos.domain.repository;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface IEspecialidadOdontologoRepositoryPort {
    Optional<EspecialidadOdontologo> findById(String id);
    EspecialidadOdontologoEntity save(EspecialidadOdontologoEntity especialidad);
    EspecialidadOdontologoEntity getReferenceById(String id);
    EspecialidadOdontologoEntity getReferenceByName(String name);
    Page<EspecialidadResponse> getEspecialidades(int page, int size, String nombre);
    Page<EspecialidadResponse> getEspecialidades(int page, int size);
    boolean existeEspecialidadByName(String name);
    long count();

    List<EspecialidadResponse> getAllEspecialidades();

    boolean existeEspecialidadById(String id);
}
