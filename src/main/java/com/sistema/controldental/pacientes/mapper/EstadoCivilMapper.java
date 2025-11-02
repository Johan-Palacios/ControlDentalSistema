package com.sistema.controldental.pacientes.mapper;

import com.sistema.controldental.pacientes.domain.model.EstadoCivil;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.EstadoCivilEntity;

import java.util.UUID;

public class EstadoCivilMapper {
    public static EstadoCivil fromEntity(EstadoCivilEntity estadoCivilEntity) {
        return EstadoCivil.builder()
                .id(estadoCivilEntity.getId().toString())
                .nombre(estadoCivilEntity.getNombre())
                .build();
    }
    public static EstadoCivilEntity toEntity(EstadoCivil estadoCivil) {
        return EstadoCivilEntity.builder()
                .nombre(estadoCivil.getNombre())
                .build();
    }
}
