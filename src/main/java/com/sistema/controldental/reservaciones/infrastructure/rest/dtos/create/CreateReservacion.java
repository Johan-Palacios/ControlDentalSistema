package com.sistema.controldental.reservaciones.infrastructure.rest.dtos.create;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record CreateReservacion(
        @NotNull (message = "{reservacion.fechaReservacion.notnull}")
        @FutureOrPresent (message = "{reservacion.fechaReservacion.presenteFuturo}")
        LocalDateTime fechaReserva,
        @NotNull (message = "{reservacion.fechaFin.notnull}")
        @FutureOrPresent (message = "{reservacion.fechaFin.presenteFuturo}")
        LocalDateTime fechaFin,
        @NotNull (message = "{reservacion.motivo.notnull}")
        @Size (min = 5, max = 255, message = "{reservacion.motivo.size}")
        String motivo,
        @NotNull (message = "{reservacion.idpaciente.notnull}")
        String idPaciente,
        @NotNull (message = "{reservacion.idodontologo.notnull}")
        String idOdontologo
) {
}
