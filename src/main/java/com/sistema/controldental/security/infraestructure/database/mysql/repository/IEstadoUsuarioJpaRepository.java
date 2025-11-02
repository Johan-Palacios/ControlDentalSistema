package com.sistema.controldental.security.infraestructure.database.mysql.repository;

import com.sistema.controldental.security.infraestructure.database.mysql.entities.EstadoUsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface IEstadoUsuarioJpaRepository extends JpaRepository<EstadoUsuarioEntity, UUID> {
    Optional<EstadoUsuarioEntity> findByDescripcion(String descripcion);
}
