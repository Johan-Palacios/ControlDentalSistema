package com.sistema.controldental.security.infraestructure.database.mysql.adapter;

import com.sistema.controldental.security.domain.model.EstadoUsuario;
import com.sistema.controldental.security.domain.repository.IEstadoUsuarioRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.exceptions.NotFindState;
import com.sistema.controldental.security.infraestructure.database.mapper.EstadoUsuarioMapper;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.EstadoUsuarioEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.repository.IEstadoUsuarioJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class EstadoUsuarioRepositoryAdapter implements IEstadoUsuarioRepositoryPort {
    private final IEstadoUsuarioJpaRepository estadoUsuarioJpaRepository;

    @Override
    public EstadoUsuario save(EstadoUsuario estadoUsuario) {
        EstadoUsuarioEntity entity = EstadoUsuarioMapper.estadoUsuarioToEntity(estadoUsuario);
        EstadoUsuarioEntity saved = estadoUsuarioJpaRepository.save(entity);
        return EstadoUsuarioMapper.estadoUsuarioEntityToEstadoUsuario(saved);
    }

    @Override
    public Optional<EstadoUsuario> findByDescripcion(String descripcion) {
        return Optional.ofNullable(estadoUsuarioJpaRepository
                .findByDescripcion(descripcion)
                .map(EstadoUsuarioMapper::estadoUsuarioEntityToEstadoUsuario)
                .orElseThrow(() -> new NotFindState(descripcion)));
    }

    @Override
    public long count() {
        return estadoUsuarioJpaRepository.count();
    }
}
