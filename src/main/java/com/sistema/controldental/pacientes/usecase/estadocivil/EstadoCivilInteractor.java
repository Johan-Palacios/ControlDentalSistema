package com.sistema.controldental.pacientes.usecase.estadocivil;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.domain.repository.IEstadoCivilPort;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class EstadoCivilInteractor implements IEstadoCivilInteractor {
    private final IEstadoCivilPort estadoCivilPort;
    @Override
    public Optional<EstadoCivil> getEstadoCivilById(String id) {
        return estadoCivilPort.getEstadoCivilPorId(id);
    }

    @Override
    public Optional<EstadoCivil> getEstadoCivilByName(String name) {
        return estadoCivilPort.getEstadoCivilPorNombre(name);
    }

    @Override
    public EstadoCivil save(EstadoCivil estadoCivil) {
        return estadoCivilPort.save(estadoCivil);
    }

    @Override
    public long count() {
        return estadoCivilPort.count();
    }

    @Override
    public EstadoCivilEntity getReferenceById(String id) {
        return estadoCivilPort.getReferenceById(id);
    }
}
