package com.sistema.controldental.reservaciones.domain.models;

import com.sistema.controldental.odontologos.domain.model.Odontologo;
import com.sistema.controldental.pacientes.domain.model.Paciente;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Reservacion {
    private String id;
    @NotNull (message = "reservacion.fechaReservacion.notnull")
    @FutureOrPresent (message = "reservacion.fechaReservacion.presenteFuturo")
    private LocalDateTime fechaReserva;
    @NotNull (message = "reservacion.fechaFin.notnull")
    @FutureOrPresent (message = "reservacion.fechaFin.presenteFuturo")
    private LocalDateTime fechaFin;
    @NotNull
    @FutureOrPresent
    private LocalDateTime creadoEn;
    @NotNull
    @FutureOrPresent
    private LocalDateTime fechaActualizacion;
    @NotBlank
    private String motivo;
    @NotBlank
    private EstadoReservacion estadoReservacion;
    @NotNull
    private Paciente paciente;
    @NotNull
    private Odontologo odontologo;
}
