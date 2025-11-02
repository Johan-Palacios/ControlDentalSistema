package com.sistema.controldental.security.usecase.users;

import com.sistema.controldental.security.domain.model.EstadoUsuario;
import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.domain.repository.IUserRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mapper.EstadoUsuarioMapper;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import com.sistema.controldental.security.usecase.exceptions.NotFindRole;
import com.sistema.controldental.security.usecase.users.estados.IEstadosInteractor;
import com.sistema.controldental.security.usecase.users.roles.IRolesInteractor;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserInteractor implements IUserInteractor {
    private final Logger logger = LoggerFactory.getLogger(UserInteractor.class);
    private final IUserRepositoryPort userRepository;
    private final IRolesInteractor rolesInteractor;
    private final IEstadosInteractor  estadosInteractor;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public User saveUser(User user, String stateName, String roleName) {
        Roles rol = rolesInteractor.getRoleByName(roleName)
                .orElseThrow(() -> new NotFindRole(roleName));

        EstadoUsuario estadoUsuario = estadosInteractor.findByDescripcion(stateName)
                .orElseThrow(() -> new NotFindRole(roleName));

        user.setRol(rol);
        user.setEstado(estadoUsuario);
        user.setHashPassword(passwordEncoder.encode(user.getHashPassword()));
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findById(UUID id) {
        try {
            return userRepository.findById(id);
        } catch (IllegalArgumentException e) {
            logger.warn("Formato UUID Inv: {}", id);
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
        try {
            return userRepository.findByEmail(email);
        }
        catch (Exception e) {
            logger.warn("Formato Email Inv: {}", email);
            return Optional.empty();
        }
    }

    @Override
    public long count() {
        return userRepository.count();
    }

    @Override
    public UserEntity getReferenceById(String id) {
        return userRepository.getReferenceById(id);
    }

    @Override
    public Page<User> findAllUserByRol(String rol, int page, int size) {
        if(!rolesInteractor.existsRoleByName(rol))
        {
            throw new NotFindRole(rol);
        }
        return userRepository.findAllByRol(rol, page, size);
    }

    @Override
    public User findUserByIdAndRole(String id, String rol) {
        return userRepository.findUserByIdAndRole(id, rol);
    }


}
