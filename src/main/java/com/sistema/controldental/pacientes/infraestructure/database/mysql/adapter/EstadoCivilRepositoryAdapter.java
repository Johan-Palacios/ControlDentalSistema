package com.sistema.controldental.pacientes.infraestructure.database.mysql.adapter;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.domain.repository.IEstadoCivilPort;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.repository.IEstadoCivilJpaRepository;
import com.sistema.controldental.pacientes.mapper.EstadoCivilMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class EstadoCivilRepositoryAdapter implements IEstadoCivilPort {
    private final IEstadoCivilJpaRepository estadoCivilJpaRepository;

    @Override
    public Optional<EstadoCivil> getEstadoCivilPorId(String id) {
        return estadoCivilJpaRepository.getEstadoCivilById(UUID.fromString(id))
                .map(EstadoCivilMapper::fromEntity);
    }

    @Override
    public Optional<EstadoCivil> getEstadoCivilPorNombre(String nombre) {
        return estadoCivilJpaRepository.getEstadoCivilByNombre(nombre)
                .map(EstadoCivilMapper::fromEntity);
    }

    @Override
    @Transactional
    public EstadoCivil save(EstadoCivil estadoCivil) {
        EstadoCivilEntity estadoCivilEntity = EstadoCivilMapper.toEntity(estadoCivil);
        return EstadoCivilMapper.fromEntity(estadoCivilJpaRepository.save(estadoCivilEntity));
    }

    @Override
    public long count() {
        return estadoCivilJpaRepository.count();
    }

    @Override
    public EstadoCivilEntity getReferenceById(String id) {
        return estadoCivilJpaRepository.getReferenceById(UUID.fromString(id));
    }
}
