package com.sistema.controldental.pacientes.usecase.paciente;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.domain.repository.IPacienteRepositoryPort;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteCreateRequest;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteListResponse;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import com.sistema.controldental.pacientes.mapper.PacienteMapper;
import com.sistema.controldental.pacientes.usecase.estadocivil.IEstadoCivilInteractor;
import com.sistema.controldental.pacientes.usecase.exceptions.NotFindEstadoCivil;
import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import com.sistema.controldental.security.domain.model.enumValidator.RolesEnum;
import com.sistema.controldental.security.infraestructure.database.exceptions.NotFindUser;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import com.sistema.controldental.security.usecase.exceptions.NotFindRole;
import com.sistema.controldental.security.usecase.users.IUserInteractor;
import com.sistema.controldental.security.usecase.users.roles.IRolesInteractor;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PacienteInteractor implements IPacienteInteractor {

    private final IPacienteRepositoryPort pacienteRepository;
    private final IEstadoCivilInteractor  estadoCivilInteractor;
    private final IUserInteractor userInteractor;
    private final IRolesInteractor  rolesInteractor;

    @Override
    public Optional<Paciente> getById(String id) {
        return pacienteRepository.getPacienteById(id);
    }

    @Override
    public PacienteResponse getByIdToResponse(String id) {
        Paciente paciente = getById(id)
                .orElseThrow(() -> new NotFindUser(id));
        return PacienteMapper.fromDomain(paciente);
    }

    @Override
    public Optional<Paciente> getByUserEmail(String userEmail) {
        return pacienteRepository.getPacienteByEmail(userEmail);
    }

    @Override
    public Paciente save(PacienteCreateRequest pacienteCreateRequest) {
        User user = PacienteMapper.fromDtoToUser(pacienteCreateRequest);
        User createdUser = userInteractor.saveUser(user, EstadosEnum.ACTIVO.getValue(), RolesEnum.PACIENTE.getValue());
        EstadoCivil estadoCivil = estadoCivilInteractor
                .getEstadoCivilByName(pacienteCreateRequest.estadoCivil())
                    .orElseThrow(() -> new NotFindEstadoCivil(
                        pacienteCreateRequest.estadoCivil()
                ));


        Roles rol = rolesInteractor.getRoleByName(RolesEnum.PACIENTE.getValue())
                .orElseThrow(() -> new NotFindRole(RolesEnum.PACIENTE.getValue()));

        Paciente paciente = PacienteMapper.fromDto(pacienteCreateRequest);
        paciente.setEstadoCivil(estadoCivil);
        RolesEntity rolReference = rolesInteractor.getReferenceById(rol.getId());
        EstadoCivilEntity estadoCivilReference = estadoCivilInteractor.getReferenceById(estadoCivil.getId());
        UserEntity userReference = userInteractor.getReferenceById(createdUser.getId());
        return pacienteRepository.save(paciente, rolReference, estadoCivilReference, userReference);
    }

    @Override
    public Page<PacienteResponse> getPacientes(int page, int size) {
        return pacienteRepository.getPacientes(page, size).map(PacienteMapper::fromDomain);
    }

    @Override
    public PacienteEntity getReferenceById(String id) {
        return pacienteRepository.getReferenceById(id);
    }

    @Override
    public boolean existsPacienteById(String id) {
        return pacienteRepository.existsPacienteById(id);
    }

    @Override
    public PacienteListResponse getPacientesList(String nombre) {
        List<PacienteResponse> listaPacientes = pacienteRepository.getPacientesListByName(nombre)
                .stream()
                .map(PacienteMapper::fromDomain)
                .toList();
        return PacienteListResponse.builder()
            .pacientes(listaPacientes)
            .build();
    }
}
