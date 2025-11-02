package com.sistema.controldental.reservaciones.infrastructure.rest.dtos.edit;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record ReprogramateRequest(
        @NotNull(message = "{reservacion.fechaFin.notnull}")
        @PastOrPresent(message = "{reservacion.fechaFin.presenteFuturo}")
        LocalDateTime fechaFin,
        @NotNull(message = "{reservacion.fechaReservacion.notnull}")
        @PastOrPresent(message = "{reservacion.fechaReservacion.presenteFuturo}")
        LocalDateTime fechaReservacion
) {
}
