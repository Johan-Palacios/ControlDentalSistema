package com.sistema.controldental.reservaciones.infrastructure.rest.dtos.view;

import com.sistema.controldental.odontologos.infraestructure.rest.dtos.view.OdontologoResponse;
import com.sistema.controldental.pacientes.infraestructure.rest.dtos.PacienteResponse;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ReservacionResponse (
    String id,
    LocalDateTime fechaReserva,
    LocalDateTime fechaFin,
    String motivo,
    EstadoReservacionResponse estadoReservacion,
    PacienteResponse paciente,
    OdontologoResponse odontologo,
    LocalDateTime creadoEn
) {}
