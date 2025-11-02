package com.sistema.controldental.reservaciones.mapper.reservaciones;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.pacientes.domain.model.Paciente;
import com.sistema.controldental.reservaciones.domain.models.EstadoReservacion;
import com.sistema.controldental.reservaciones.domain.models.Reservacion;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.EstadoReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.mysql.entities.ReservacionEntity;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create.CreateReservacion;
import com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view.ReservacionResponse;

public interface IReservacionesMapper {
    ReservacionEntity toEntity(Reservacion reservacion);
    Reservacion fromInfrastructure(ReservacionEntity reservacionEntity);
    Reservacion toDomain(CreateReservacion createReservacion, Paciente paciente, Odontologo odontologo, EstadoReservacion estado);
    ReservacionResponse toResponse(Reservacion reservacion);
    EstadoReservacionEntity toProxy(EstadoReservacion estadoReservacion);
}
