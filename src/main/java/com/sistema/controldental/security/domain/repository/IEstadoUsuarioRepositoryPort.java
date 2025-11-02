package com.sistema.controldental.security.domain.repository;

import com.sistema.controldental.security.domain.model.EstadoUsuario;

import java.util.Optional;

public interface IEstadoUsuarioRepositoryPort {
    EstadoUsuario save(EstadoUsuario estadoUsuario);
    Optional<EstadoUsuario> findByDescripcion(String descripcion);
    long count();
}
