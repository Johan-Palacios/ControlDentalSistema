package com.sistema.controldental.recepcionista.infrastructure.rest.dtos.view;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Builder;
import lombok.NonNull;

@Builder
public record RecepcionistaResponse(
        @NotNull
        @NotBlank
        String id,
        @NotNull
        @NotBlank
        String nombre,
        @NotNull
        @NotBlank
        String email,
        @Null
        @NonNull
        String estado
) {
}
