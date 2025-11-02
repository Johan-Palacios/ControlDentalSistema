package com.sistema.controldental.pacientes.usecase.paciente;

import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteCreateRequest;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteListResponse;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;

import javax.management.relation.RoleNotFoundException;
import java.util.Optional;

public interface IPacienteInteractor {
    Optional<Paciente> getById(String id);
    PacienteResponse getByIdToResponse(String id);
    Optional<Paciente> getByUserEmail(String userEmail);
    Paciente save(PacienteCreateRequest pacienteCreateRequest);
    Page<PacienteResponse> getPacientes(int page, int size);
    PacienteEntity getReferenceById(String id);

    boolean existsPacienteById(@NotNull(message = "reservacion.idpaciente.notnull") String id);

    PacienteListResponse getPacientesList(String nombre);
}
