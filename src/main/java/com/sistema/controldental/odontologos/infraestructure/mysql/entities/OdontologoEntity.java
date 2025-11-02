package com.sistema.controldental.odontologos.infraestructure.mysql.entities;

import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name =  "ODONTOLOGOS")
public class OdontologoEntity {
    @Id
    @Column(name = "id")
    private UUID id;
    @OneToOne(fetch = FetchType.EAGER)
    @MapsId
    @JoinColumn(name = "id")
    private UserEntity user;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "especialidad", referencedColumnName = "id")
    private EspecialidadOdontologoEntity especialidadOdontologo;
    @Column(name = "no_colegiado", unique = true, nullable = false)
    private int noColegiado;
}
