package com.sistema.controldental.security.domain.repository;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IRoleRepositoryPort {
    Optional<Roles> findByNombre(String nombre);
    RolesEntity getReferenceById(String id);
    List<Roles> findAll();
    Roles save(Roles role);
    long count();

    boolean existsRoleByName(String rol);
}