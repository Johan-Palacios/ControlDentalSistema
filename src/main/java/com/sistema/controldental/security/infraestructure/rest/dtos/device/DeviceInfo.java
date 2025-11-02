package com.sistema.controldental.security.infraestructure.rest.dtos.device;

import com.sistema.controldental.security.domain.model.annotation.ValidIp;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DeviceInfo(
        @ValidIp
        String ip,
        @NotNull
        @NotBlank
        String userAgent,
        @NotNull
        @NotBlank
        String deviceType
) {}