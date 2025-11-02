package com.sistema.controldental.pacientes.infraestructure.database.mysql.repository;

import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface IEstadoCivilJpaRepository extends JpaRepository<EstadoCivilEntity, UUID> {
    Optional<EstadoCivilEntity> getEstadoCivilById(UUID id);
    Optional<EstadoCivilEntity> getEstadoCivilByNombre(String nombre);
}
