package com.sistema.controldental.security.usecase.users;


import com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view.RecepcionistaResponse;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import org.springframework.data.domain.Page;

import java.util.Optional;
import java.util.UUID;

public interface IUserInteractor {
    User saveUser(User user, String stateName, String roleName);
    Optional<User> findById(UUID id);
    Optional<User> findByEmail(String email);
    long count();
    UserEntity getReferenceById(String id);
    Page<User> findAllUserByRol(String stateName, int page, int size);

    User findUserByIdAndRole(String id, String rol);
}
