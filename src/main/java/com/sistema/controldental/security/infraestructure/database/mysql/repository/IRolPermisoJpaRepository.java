package com.sistema.controldental.security.infraestructure.database.mysql.repository;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RefreshTokenEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolPermisoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IRolPermisoJpaRepository extends JpaRepository<RolPermisoEntity, UUID> {


}
