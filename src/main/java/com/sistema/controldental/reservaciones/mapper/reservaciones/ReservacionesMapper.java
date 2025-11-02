package com.sistema.controldental.reservaciones.mapper.reservaciones;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.odontologos.mapper.IOdontologoMapper;
import com.sistema.controldental.odontologos.mapper.OdontologoMapper;
import com.sistema.controldental.odontologos.usecase.odontologo.IOdontologoInteractor;
import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import com.sistema.controldental.pacientes.mapper.PacienteMapper;
import com.sistema.controldental.pacientes.usecase.paciente.IPacienteInteractor;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create.CreateReservacion;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.ReservacionResponse;
import com.sistema.controldental.reservaciones.mapper.estadoreservacion.EstadoReservacionMapper;
import com.sistema.controldental.reservaciones.usecase.estadoreservacion.IEstadoReservacionInteractor;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
public class ReservacionesMapper implements IReservacionesMapper{
    private final IEstadoReservacionInteractor  estadoReservacionInteractor;
    private final IOdontologoInteractor odontologoInteractor;
    private final IPacienteInteractor pacienteInteractor;
    private final IOdontologoMapper odontologoMapper;
    private final Logger logger = LoggerFactory.getLogger(ReservacionesMapper.class);

    @Override
    public ReservacionEntity toEntity(Reservacion reservacion) {
        EstadoReservacionEntity estadoReservacion = estadoReservacionInteractor.getReferenceById(reservacion.getEstadoReservacion().getId());
        OdontologoEntity odontologo = odontologoInteractor.getReferenceById(reservacion.getOdontologo().getId());
        PacienteEntity paciente = pacienteInteractor.getReferenceById(reservacion.getPaciente().getId());
        return ReservacionEntity.builder()
                .estadoReservacion(estadoReservacion)
                .creadoEn(reservacion.getCreadoEn())
                .fechaReserva(reservacion.getFechaReserva())
                .fechaFin(reservacion.getFechaFin())
                .fechaActualizacion(reservacion.getFechaActualizacion())
                .odontologo(odontologo)
                .paciente(paciente)
                .motivo(reservacion.getMotivo())
                .build();
    }

    @Override
    public Reservacion fromInfrastructure(ReservacionEntity reservacionEntity) {
        EstadoReservacion estado = EstadoReservacionMapper.fromInfrastructure(reservacionEntity.getEstadoReservacion());
        Paciente paciente = PacienteMapper.fromEntity(reservacionEntity.getPaciente());
        Odontologo odontologo = odontologoMapper.fromEntity(reservacionEntity.getOdontologo());
        return Reservacion.builder()
                .id(reservacionEntity.getId().toString())
                .motivo(reservacionEntity.getMotivo())
                .creadoEn(reservacionEntity.getCreadoEn())
                .estadoReservacion(estado)
                .fechaReserva(reservacionEntity.getFechaReserva())
                .fechaFin(reservacionEntity.getFechaFin())
                .odontologo(odontologo)
                .paciente(paciente)
                .build();
    }


    @Override
    public Reservacion toDomain(CreateReservacion createReservacion, Paciente paciente, Odontologo odontologo, EstadoReservacion estado) {
         return Reservacion.builder()
                .paciente(paciente)
                .odontologo(odontologo)
                .creadoEn(LocalDateTime.now())
                 .fechaReserva(createReservacion.fechaReserva())
                 .fechaFin(createReservacion.fechaFin())
                .fechaActualizacion(LocalDateTime.now())
                .motivo(createReservacion.motivo())
                .estadoReservacion(estado)
                .build();
    }

    @Override
    public ReservacionResponse toResponse(Reservacion reservacion) {
        return ReservacionResponse.builder()
                .id(reservacion.getId())
                .motivo(reservacion.getMotivo())
                .paciente(PacienteMapper.fromDomain(reservacion.getPaciente()))
                .odontologo(odontologoMapper.toResponse(reservacion.getOdontologo()))
                .estadoReservacion(EstadoReservacionMapper.toResponse(reservacion.getEstadoReservacion()))
                .creadoEn(reservacion.getCreadoEn())
                .fechaFin(reservacion.getFechaFin())
                .fechaReserva(reservacion.getFechaReserva())
                .build();
    }

    @Override
    public EstadoReservacionEntity toProxy(EstadoReservacion estadoReservacion) {
        return estadoReservacionInteractor.getReferenceById(estadoReservacion.getId());
    }


}
