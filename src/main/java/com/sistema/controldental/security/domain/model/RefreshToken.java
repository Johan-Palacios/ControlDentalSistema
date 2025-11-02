package com.sistema.controldental.security.domain.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sistema.controldental.security.domain.model.annotation.ValidIp;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ManyToAny;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
public class RefreshToken {
    @NotNull
    @NotBlank (message = "{refreshtoken.id.notblank}")
    private String id;
    @NotNull
    @NotBlank (message = "{refreshtoken.token.notblank}")
    private String token;
    @NotNull
    @NotBlank
    @ValidIp
    private String ip;
    @NotNull
    @NotBlank (message = "{refreshtoken.dispositivo.notblank}")
    private String dispositivo;
    @PastOrPresent
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaCreacion;
    @Future
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaExpiracion;
    private String idUsuario;

    public boolean isValid() {
        return fechaExpiracion.isBefore(LocalDateTime.now());
    }
}
