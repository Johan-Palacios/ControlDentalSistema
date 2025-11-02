package com.sistema.controldental.security.usecase.users.estados;

import com.sistema.controldental.security.domain.model.EstadoUsuario;

import java.util.Optional;

public interface IEstadosInteractor {
    EstadoUsuario save(EstadoUsuario estadoUsuario);
    Optional<EstadoUsuario> findByDescripcion(String descripcion);
    long count();
}
