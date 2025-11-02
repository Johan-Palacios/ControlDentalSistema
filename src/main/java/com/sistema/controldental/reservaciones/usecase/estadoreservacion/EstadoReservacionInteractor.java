package com.sistema.controldental.reservaciones.usecase.estadoreservacion;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.repository.IEstadoReservacionRepositoryPort;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class EstadoReservacionInteractor implements IEstadoReservacionInteractor{
    private final IEstadoReservacionRepositoryPort  estadoReservacionRepository;
    @Override
    public EstadoReservacion save(EstadoReservacion estadoReservacion) {
        return estadoReservacionRepository.save(estadoReservacion);
    }

    @Override
    public List<EstadoReservacion> getAll() {
        return estadoReservacionRepository.getAll();
    }

    @Override
    public EstadoReservacion getById(String id) {
        return estadoReservacionRepository.getById(id);
    }

    @Override
    public EstadoReservacion getByName(String name) {
        return estadoReservacionRepository.getByName(name);
    }

    @Override
    public EstadoReservacionEntity getReferenceById(String id) {
        return estadoReservacionRepository.getReferenceById(id);
    }

    @Override
    public long count() {
        return estadoReservacionRepository.count();
    }

    @Override
    public boolean existsById(String id) {
        return estadoReservacionRepository.existsById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return estadoReservacionRepository.existByName(name);
    }

    @Override
    public EstadoReservacionEntity getReferenceByName(String name) {
        return estadoReservacionRepository.getReferenceByName(name);
    }

    @Override
    public EstadoReservacion findById(String id) {
        return estadoReservacionRepository.findById(id);
    }
}
