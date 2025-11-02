package com.sistema.controldental.reservaciones.infrastructure.mysql.entities;

import com.sistema.controldental.odontologos.infraestructure.mysql.entities.OdontologoEntity;
import com.sistema.controldental.pacientes.infraestructure.database.mysql.entities.PacienteEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "RESERVACIONES")
public class ReservacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column(name = "id")
    private UUID id;
    @Column (name = "fecha_reserva")
    private LocalDateTime fechaReserva;
    @Column (name = "fecha_fin")
    private LocalDateTime fechaFin;
    @Column (name = "creado_en")
    private LocalDateTime creadoEn;
    @Column (name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    @Column (name = "motivo")
    private String motivo;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_reservacion", referencedColumnName = "id")
    private EstadoReservacionEntity estadoReservacion;
    @ManyToOne(fetch =  FetchType.EAGER)
    @JoinColumn (name = "id_paciente", referencedColumnName = "id")
    private PacienteEntity paciente;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn (name = "id_odontologo", referencedColumnName = "id")
    private OdontologoEntity odontologo;
}
