package com.sistema.controldental.security.infraestructure.database.mysql.adapter;

import com.sistema.controldental.security.domain.model.Roles;
import com.sistema.controldental.security.domain.repository.IRoleRepositoryPort;
import com.sistema.controldental.security.infraestructure.database.mapper.RolesMapper;
import com.sistema.controldental.security.infraestructure.database.mysql.entities.RolesEntity;
import com.sistema.controldental.security.infraestructure.database.mysql.repository.IRolJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class RolesRepositoryAdapter implements IRoleRepositoryPort {
    private final IRolJpaRepository rolJpaRepository;

    @Override
    public Optional<Roles> findByNombre(String nombre) {
        return rolJpaRepository.findByNombre(nombre).map(RolesMapper::roleEntityToRole);
    }

    @Override
    public RolesEntity getReferenceById(String id) {
        return rolJpaRepository.getReferenceById(UUID.fromString(id));
    }

    @Override
    public List<Roles> findAll() {
        return rolJpaRepository.findAll().stream()
                .map(RolesMapper::roleEntityToRole)
                .collect(Collectors.toList());
    }

    @Override
    public Roles save(Roles role) {
        return RolesMapper.roleEntityToRole(rolJpaRepository.save(RolesMapper.roleToRoleEntity(role)));
    }

    @Override
    public long count() {
        return rolJpaRepository.count();
    }

    @Override
    public boolean existsRoleByName(String rol) {
        return rolJpaRepository.existsByNombre(rol);
    }
}
