package com.sistema.controldental.reservaciones.domain.repository;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;

import java.util.List;

public interface IEstadoReservacionRepositoryPort {
    EstadoReservacion save(EstadoReservacion  estadoReservacion);
    List<EstadoReservacion> getAll();
    EstadoReservacion getById(String id);
    EstadoReservacionEntity getReferenceById(String id);
    long count();

    boolean existsById(String id);

    EstadoReservacion getByName(String name);

    boolean existByName(String name);

    EstadoReservacionEntity getReferenceByName(String name);

    EstadoReservacion findById(String id);
}
