package com.sistema.controldental.reservaciones.infrastructure.mysql.repository;

import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface IEstadoReservacionJpaRepository extends JpaRepository<EstadoReservacionEntity, UUID> {
    Optional<EstadoReservacionEntity> findByNombre(String nombre);

    boolean existsByNombre(String nombre);

    EstadoReservacionEntity getReferenceByNombre(String nombre);
}
