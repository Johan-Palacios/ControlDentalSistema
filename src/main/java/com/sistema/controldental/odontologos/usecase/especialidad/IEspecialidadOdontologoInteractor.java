package com.sistema.controldental.odontologos.usecase.especialidad;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.create.EspecialidadCreateRequest;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface IEspecialidadOdontologoInteractor {
     Optional<EspecialidadOdontologo> getById(String id);
     EspecialidadOdontologoEntity getReferenceById(String id);
     EspecialidadOdontologoEntity getReferenceByName(String name);
     EspecialidadOdontologo save(EspecialidadOdontologo especialidadOdontologo);
     boolean existEspecialidadByName(String name);
     long count();
     EspecialidadOdontologo createEspecialidad(@Valid EspecialidadCreateRequest especialidadCreateRequest);
    EspecialidadResponse getByIdToResponse(String id);
    Page<EspecialidadResponse> getEspecialidades(int page, int size, String nombre);
    List<EspecialidadResponse> getEspecialidades();

    boolean existEspecialidadById(@NotBlank @NotNull String id);
}
