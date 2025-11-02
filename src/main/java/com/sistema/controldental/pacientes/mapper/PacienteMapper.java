package com.sistema.controldental.pacientes.mapper;

import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteCreateRequest;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import com.sistema.controldental.security.domain.model.User;
import com.sistema.controldental.security.infraestructure.database.mapper.UserMapper;
import com.sistema.controldental.security.usecase.mapper.UserSessionMapper;

import java.util.UUID;

public class PacienteMapper {
    public static Paciente fromEntity(PacienteEntity pacienteEntity) {
        return Paciente.builder()
                .id(pacienteEntity.getId().toString())
                .estadoCivil(EstadoCivilMapper.fromEntity(pacienteEntity.getEstadoCivil()))
                .fechaNacimiento(pacienteEntity.getFechaNacimiento())
                .historiaMedica(pacienteEntity.getHistoriaMedica())
                .historiaOdontologica(pacienteEntity.getHistoriaOdontologica())
                .usuario(UserMapper.userEntityToUser(pacienteEntity.getUser()))
                .build();
    }
    public static PacienteEntity toEntity(Paciente paciente) {
        return PacienteEntity.builder()
                .estadoCivil(EstadoCivilMapper.toEntity(paciente.getEstadoCivil()))
                .fechaNacimiento(paciente.getFechaNacimiento())
                .historiaMedica(paciente.getHistoriaMedica())
                .historiaOdontologica(paciente.getHistoriaOdontologica())
                .build();
    }

    public static User fromDtoToUser(PacienteCreateRequest pacienteCreateRequest) {
        return User.builder()
                .nombre(pacienteCreateRequest.nombre())
                .email(pacienteCreateRequest.email())
                .imagen(pacienteCreateRequest.imagen())
                .hashPassword(pacienteCreateRequest.password())
                .build();
    }

    public static Paciente fromDto(PacienteCreateRequest  pacienteDto) {
        return Paciente.builder()
                .fechaNacimiento(pacienteDto.fechaNacimiento())
                .historiaMedica(pacienteDto.historiaMedica())
                .historiaOdontologica(pacienteDto.historiaOdontologica())
                .build();
    }

    public static PacienteResponse fromDomain(Paciente paciente) {
        return PacienteResponse.builder()
                .usuario(UserSessionMapper.userToUserSession(paciente.getUsuario()))
                .id(paciente.getId())
                .estadoCivil(paciente.getEstadoCivil())
                .fechaNacimiento(paciente.getFechaNacimiento())
                .historiaMedica(paciente.getHistoriaMedica())
                .historiaOdontologica(paciente.getHistoriaOdontologica())
                .build();
    }
}
