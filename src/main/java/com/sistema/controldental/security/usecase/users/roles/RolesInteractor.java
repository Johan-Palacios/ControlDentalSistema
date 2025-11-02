package com.sistema.controldental.security.usecase.users.roles;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.repository.IRoleRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.usecase.exceptions.NotFindRole;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.Optional;

@AllArgsConstructor
@Service
public class RolesInteractor implements IRolesInteractor {
    private final IRoleRepositoryPort roleRepository;

    @Override
    public Optional<Roles> getRoleByName(String name) {
        return roleRepository.findByNombre(name);
    }

    @Override
    public Roles save(Roles role) {
        return roleRepository.save(role);
    }

    @Override
    public long count() {
        return roleRepository.count();
    }

    @Override
    public RolesEntity getReferenceById(String id) {
        return roleRepository.getReferenceById(id);
    }

    public RolesEntity getReferenceByName(String name){
        Roles rol = getRoleByName(name).orElseThrow(() -> new NotFindRole(name));
        return getReferenceById(rol.getId());
    }

    @Override
    public boolean existsRoleByName(String rol) {
        return roleRepository.existsRoleByName(rol);
    }

}
