package com.sistema.controldental.security.usecase.users.roles;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;

import java.util.Optional;

public interface IRolesInteractor {
    Optional<Roles> getRoleByName(String name);
    Roles save(Roles role);
    long count();
    RolesEntity getReferenceById(String id);
    RolesEntity getReferenceByName(String name);

    boolean existsRoleByName(String rol);
}
