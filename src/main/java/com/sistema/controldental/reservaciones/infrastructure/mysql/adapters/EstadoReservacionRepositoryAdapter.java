package com.sistema.controldental.reservaciones.infrastructure.mysql.adapters;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.repository.IEstadoReservacionRepositoryPort;
import com.sistema.controldental.reservaciones.exceptions.NotFindEstadoReservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.repository.IEstadoReservacionJpaRepository;
import com.sistema.controldental.reservaciones.mapper.estadoreservacion.EstadoReservacionMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class EstadoReservacionRepositoryAdapter implements IEstadoReservacionRepositoryPort {
    private final IEstadoReservacionJpaRepository  estadoReservacionJpaRepository;

    @Override
    @Transactional (rollbackFor = Exception.class)
    public EstadoReservacion save(EstadoReservacion estadoReservacion) {
         EstadoReservacionEntity entity = EstadoReservacionMapper.toEntity(estadoReservacion);
         return EstadoReservacionMapper.fromInfrastructure(estadoReservacionJpaRepository.save(entity));
    }

    @Override
    public List<EstadoReservacion> getAll() {
        return estadoReservacionJpaRepository
                .findAll()
                .stream()
                .map(EstadoReservacionMapper::fromInfrastructure)
                .toList();
    }

    @Override
    public EstadoReservacion getById(String id) {
        return EstadoReservacionMapper
                .fromInfrastructure(estadoReservacionJpaRepository
                .findById(UUID.fromString(id))
                .orElseThrow(() -> new NotFindEstadoReservacion(id)));
    }

    @Override
    public EstadoReservacionEntity getReferenceById(String id) {
        return estadoReservacionJpaRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public long count() {
        return estadoReservacionJpaRepository.count();
    }

    @Override
    public boolean existsById(String id) {
        return estadoReservacionJpaRepository.existsById(UUID.fromString(id));
    }

    @Override
    public EstadoReservacion getByName(String name) {
        return EstadoReservacionMapper
                .fromInfrastructure(estadoReservacionJpaRepository
                .findByNombre(name)
                .orElseThrow(()  -> new NotFindEstadoReservacion(name)));
    }

    @Override
    public boolean existByName(String name) {
        return estadoReservacionJpaRepository.existsByNombre(name);
    }

    @Override
    public EstadoReservacionEntity getReferenceByName(String name) {
        return estadoReservacionJpaRepository.getReferenceByNombre(name);
    }

    @Override
    public EstadoReservacion findById(String id) {
        return EstadoReservacionMapper
                .fromInfrastructure(estadoReservacionJpaRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new NotFindEstadoReservacion(id)));
    }
}
