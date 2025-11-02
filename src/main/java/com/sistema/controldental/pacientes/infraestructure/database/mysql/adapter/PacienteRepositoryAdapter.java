package com.sistema.controldental.pacientes.infraestructure.database.mysql.adapter;

import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.domain.repository.IPacienteRepositoryPort;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.mapper.PacienteMapper;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.repository.IPacienteJpaRepository;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class PacienteRepositoryAdapter implements IPacienteRepositoryPort {
    private final IPacienteJpaRepository pacienteRepository;
    private final Logger logger = LoggerFactory.getLogger(PacienteRepositoryAdapter.class);

    @Override
    public Optional<Paciente> getPacienteById(String id) {
        return pacienteRepository.findByUserId(UUID.fromString(id)).map(PacienteMapper::fromEntity);
    }

    @Override
    public Optional<Paciente> getPacienteByEmail(String email) {
        return pacienteRepository.findByUserEmail(email).map(PacienteMapper::fromEntity);
    }

    @Transactional
    @Override
    public Paciente save(Paciente paciente, RolesEntity rol, EstadoCivilEntity estadoCivil, UserEntity user) {
        PacienteEntity pacienteEntity = PacienteMapper.toEntity(paciente);
        pacienteEntity.setUser(user);
        pacienteEntity.getUser().setRol(rol);
        pacienteEntity.setEstadoCivil(estadoCivil);
        return PacienteMapper.fromEntity(pacienteRepository.save(pacienteEntity));
    }

    @Override
    public Page<Paciente> getPacientes(int page, int size) {
        return pacienteRepository.findAll(PageRequest.of(page, size)).map(PacienteMapper::fromEntity);
    }

    @Override
    public PacienteEntity getReferenceById(String id) {
        return pacienteRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public boolean existsPacienteById(String id) {
        return pacienteRepository.existsById(UUID.fromString(id));
    }

    @Override
    public List<Paciente> getPacientesListByName(String nombre) {
        return pacienteRepository.findAllByUserNombreContainingIgnoreCase(nombre)
                .stream()
                .map(PacienteMapper::fromEntity)
                .toList();
    }
}
