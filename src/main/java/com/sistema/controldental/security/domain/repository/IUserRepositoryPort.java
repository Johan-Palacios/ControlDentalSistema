package com.sistema.controldental.security.domain.repository;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IUserRepositoryPort {
    Optional<User> findByEmail(String email);
    User save(User user);
    Optional<User> findById(UUID id);
    long count();
    UserEntity getReferenceById(String id);
    Page<User> findAllByRol(String rol, int page, int size);

    User findUserByIdAndRole(String id, String rol);
}
