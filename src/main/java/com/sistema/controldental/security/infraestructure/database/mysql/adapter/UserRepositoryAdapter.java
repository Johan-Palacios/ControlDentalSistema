package com.sistema.controldental.security.infraestructure.database.mysql.adapter;

import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.domain.repository.IEstadoUsuarioRepositoryPort;
import com.sistema.controldental.security.domain.repository.IRoleRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.repository.IUserJpaRepository;
import com.sistema.controldental.security.domain.repository.IUserRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mapper.UserMapper;
import com.sistema.controldental.security.usecase.exceptions.NotFindRole;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@Repository
public class UserRepositoryAdapter implements IUserRepositoryPort {
    private final Logger logger = LoggerFactory.getLogger(UserRepositoryAdapter.class);
    private final IUserJpaRepository userJpaRepository;
    private final IRoleRepositoryPort roleRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(UserMapper::userEntityToUser);
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity userEntity = UserMapper.userToUserEntity(user);
        RolesEntity rolManaged = roleRepository.getReferenceById(user.getRol().getId());
        userEntity.setRol(rolManaged);
        return UserMapper.userEntityToUser(userJpaRepository.save(userEntity));
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findUserById(id).map(UserMapper::userEntityToUser);
    }

    @Override
    public long count() {
        return userJpaRepository.count();
    }

    @Override
    public UserEntity getReferenceById(String id) {
        return userJpaRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public Page<User> findAllByRol(String rol, int page, int size) {
        return userJpaRepository.findAllByRolNombre(rol, PageRequest.of(page, size)).map(UserMapper::userEntityToUser);
    }

    @Override
    public User findUserByIdAndRole(String id, String rol) {
        return UserMapper.userEntityToUser(userJpaRepository.findUserByIdAndRolNombre(UUID.fromString(id), rol));
    }

}
