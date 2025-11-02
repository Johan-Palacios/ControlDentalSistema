package com.sistema.controldental.pacientes.domain.repository;

import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteListResponse;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface IPacienteRepositoryPort {
    Optional<Paciente> getPacienteById(String id);
    Optional<Paciente> getPacienteByEmail(String email);
    Paciente save(Paciente paciente, RolesEntity role, EstadoCivilEntity estadoCivil, UserEntity user);
    Page<Paciente> getPacientes(int page, int size);

    PacienteEntity getReferenceById(String id);

    boolean existsPacienteById(String id);

    List<Paciente> getPacientesListByName(String nombre);
}
