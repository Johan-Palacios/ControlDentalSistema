package com.sistema.controldental.security.usecase.users.estados;

import com.sistema.controldental.security.domain.model.EstadoUsuario;
import com.sistema.controldental.security.domain.repository.IEstadoUsuarioRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class EstadosInteractor implements IEstadosInteractor {
    private final IEstadoUsuarioRepositoryPort estadoUsuarioRepository;

    @Override
    public EstadoUsuario save(EstadoUsuario estadoUsuario) {
        return estadoUsuarioRepository.save(estadoUsuario);
    }

    @Override
    public Optional<EstadoUsuario> findByDescripcion(String descripcion) {
        return estadoUsuarioRepository.findByDescripcion(descripcion);
    }

    @Override
    public long count() {
        return estadoUsuarioRepository.count();
    }
}
