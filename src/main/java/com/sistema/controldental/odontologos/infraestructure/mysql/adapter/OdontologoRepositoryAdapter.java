package com.sistema.controldental.odontologos.infraestructure.mysql.adapter;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.domain.repository.IOdontologoRepositoryPort;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.mysql.repository.IOdontologoJpaRepository;
import com.sistema.controldental.odontologos.infraestructure.mysql.specification.OdontologoSpecifications;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.filters.OdontologoFilter;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoResponse;
import com.sistema.controldental.odontologos.mapper.OdontologoMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class OdontologoRepositoryAdapter implements IOdontologoRepositoryPort {
    private final IOdontologoJpaRepository odontologoJpaRepository;
    private final OdontologoMapper odontologoMapper;

    @Override
    public Optional<Odontologo> findByEmail(String email) {
        return odontologoJpaRepository.findByUserEmail(email).map(odontologoMapper::fromEntity);
    }

    @Override
    public Odontologo save(OdontologoEntity odontologo) {
        return odontologoMapper.fromEntity(odontologoJpaRepository.save(odontologo));
    }

    @Override
    public boolean existNoColegiado(int number) {
        return odontologoJpaRepository.existsByNoColegiado(number);
    }

    @Override
    public Page<OdontologoResponse> getOdontologos(int page, int size, OdontologoFilter filter) {
        var spec = OdontologoSpecifications.withFilter(filter);
        return odontologoJpaRepository.findAll(spec, PageRequest.of(page, size)).map(odontologoMapper::fromInfrastructureToResponse);
    }

    @Override
    public Optional<OdontologoResponse> getOdontologo(String id) {
        return Optional.ofNullable(odontologoMapper.fromInfrastructureToResponse(odontologoJpaRepository.getReferenceById(UUID.fromString(id))));
    }

    @Override
    public long count() {
        return odontologoJpaRepository.count();
    }

    @Override
    public boolean existOdontologoById(String id) {
        return odontologoJpaRepository.existsById(UUID.fromString(id));
    }

    @Override
    public Odontologo getById(String id) {
        return odontologoMapper.fromEntity(odontologoJpaRepository.getById(UUID.fromString(id)));
    }

    @Override
    public OdontologoEntity getReferenceById(String id) {
        return odontologoJpaRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public List<Odontologo> getOdontologoByEspecialidadId(String id) {
        return odontologoJpaRepository.findAllByEspecialidadOdontologoId(UUID.fromString(id))
                .stream()
                .map(odontologoMapper::fromEntity)
                .toList();
    }

    @Override
    public List<Odontologo> getListOdontologos() {
        return odontologoJpaRepository.findAll().stream().map(odontologoMapper::fromEntity).toList();
    }
}