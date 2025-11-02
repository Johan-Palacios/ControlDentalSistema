package com.sistema.controldental.security.domain.repository;

import com.sistema.controldental.security.domain.model.Permisos;

import java.util.List;
import java.util.UUID;

public interface IPermissionRepositoryPort {
    List<Permisos> findByRoleId(UUID roleId);
    List<String> findPermissionNamesByRoleId(UUID roleId);
}