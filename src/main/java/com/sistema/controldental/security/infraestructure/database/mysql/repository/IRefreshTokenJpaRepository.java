package com.sistema.controldental.security.infraestructure.database.mysql.repository;

import com.sistema.controldental.security.infraestructure.database.mysql.entities.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IRefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, UUID> {


}
