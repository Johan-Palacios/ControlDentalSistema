package com.sistema.controldental.security.infraestructure.database.mysql.repository;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface IUserJpaRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findUserById(UUID id);
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);
    Page<UserEntity> findAllByRolNombre(String rolNombre, Pageable pageable);

    UserEntity findUserByIdAndRolNombre(UUID id, String rolNombre);
}
