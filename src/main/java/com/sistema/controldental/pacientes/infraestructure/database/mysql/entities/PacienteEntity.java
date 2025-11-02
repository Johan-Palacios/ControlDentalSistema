package com.sistema.controldental.pacientes.infraestructure.database.mysql.entities;

import com.sistema.controldental.security.infraestructure.database.mysql.entities.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "PACIENTES")
public class PacienteEntity {
    @Id
    @Column(name = "id")
    private UUID id;
    @OneToOne(fetch = FetchType.EAGER)
    @MapsId
    @JoinColumn(name = "id")
    private UserEntity user;
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "historia_medica")
    private String historiaMedica;
    @Column (name = "historia_odontologica")
    private String historiaOdontologica;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_civil", referencedColumnName = "id")
    private EstadoCivilEntity estadoCivil;
}
