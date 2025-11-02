package com.sistema.controldental.odontologos.infraestructure.mysql.adapter;

import com.sistema.controldental.odontologos.domain.model.EspecialidadOdontologo;
import com.sistema.controldental.odontologos.domain.repository.IEspecialidadOdontologoRepositoryPort;
import com.sistema.controldental.odontologos.exceptions.NotFindEspecialidadOdontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.EspecialidadOdontologoEntity;
import com.sistema.controldental.odontologos.infraestructure.mysql.repository.IEspecialidadJpaRepository;
import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.EspecialidadResponse;
import com.sistema.controldental.odontologos.mapper.EspecialidadOdontologoMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@AllArgsConstructor
public class EspecialidadRepositoryAdapter implements IEspecialidadOdontologoRepositoryPort {
    private final IEspecialidadJpaRepository iEspecialidadJpaRepository;

    @Override
    public Optional<EspecialidadOdontologo> findById(String id) {
        return iEspecialidadJpaRepository.findById(UUID.fromString(id)).map(EspecialidadOdontologoMapper::fromEntity);
    }

    @Override
    public EspecialidadOdontologoEntity save(EspecialidadOdontologoEntity especialidad) {
        return iEspecialidadJpaRepository.save(especialidad);
    }

    @Override
    public EspecialidadOdontologoEntity getReferenceById(String id) {
        return iEspecialidadJpaRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public EspecialidadOdontologoEntity getReferenceByName(String name) {
        return iEspecialidadJpaRepository.getReferenceByNombre(name)
                .orElseThrow(() -> new NotFindEspecialidadOdontologo(name));
    }

    @Override
    public Page<EspecialidadResponse> getEspecialidades(int page, int size, String nombre) {
        return iEspecialidadJpaRepository
                .findByNombreContainingIgnoreCase(nombre, PageRequest.of(page, size))
                .map(EspecialidadOdontologoMapper::fromInfrastructureToResponse);
    }

    @Override
    public Page<EspecialidadResponse> getEspecialidades(int page, int size) {
        return iEspecialidadJpaRepository
                .findAll(PageRequest.of(page, size))
                .map(EspecialidadOdontologoMapper::fromInfrastructureToResponse);
    }

    @Override
    public long count() {
        return iEspecialidadJpaRepository.count();
    }

    @Override
    public List<EspecialidadResponse> getAllEspecialidades() {
        return iEspecialidadJpaRepository
                .findAll()
                .stream()
                .map(EspecialidadOdontologoMapper::fromInfrastructureToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existeEspecialidadById(String id) {
        return iEspecialidadJpaRepository.existsById(UUID.fromString(id));
    }

    @Override
    public boolean existeEspecialidadByName(String name) {
        return iEspecialidadJpaRepository.existsByNombre(name);
    }
}
