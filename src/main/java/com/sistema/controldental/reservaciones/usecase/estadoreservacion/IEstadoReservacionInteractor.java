package com.sistema.controldental.reservaciones.usecase.estadoreservacion;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface IEstadoReservacionInteractor {
    EstadoReservacion save(EstadoReservacion estadoReservacion);
    List<EstadoReservacion> getAll();
    EstadoReservacion getById(String id);
    EstadoReservacion getByName(String name);
    EstadoReservacionEntity getReferenceById(String id);
    long count();
    boolean existsById(String id);
    boolean existsByName(String name);

    EstadoReservacionEntity getReferenceByName(String name);

    EstadoReservacion findById(String id);
}
