package com.sistema.controldental.security.infraestructure.database.mysql.repository;

import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IRolJpaRepository extends JpaRepository<RolesEntity, UUID> {
    Optional<RolesEntity> findByNombre(String name);

    boolean existsByNombre(String nombre);
}
