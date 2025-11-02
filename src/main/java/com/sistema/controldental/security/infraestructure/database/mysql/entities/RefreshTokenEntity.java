package com.sistema.controldental.security.infraestructure.database.mysql.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Getter
@Setter
@Table(name = "REFRESH_TOKENS")
public class RefreshTokenEntity {
    @Id
    @Column (name = "id")
    private UUID id;
    @Column (name = "token")
    private String token;
    @Column (name = "ip")
    private String ip;
    @Column (name = "dispositivo")
    private String dispositivo;
    @Column (name = "fechaCreacion")
    private LocalDateTime fechaCreacion;
    @Column (name = "fechaExpiracion")
    private LocalDateTime fechaExpiracion;
    @Column (name = "revocado")
    private Boolean revocado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario")
    private UserEntity usuario;
}
