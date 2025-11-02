package com.sistema.controldental.odontologos.infraestructure.mysql.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "ESPECIALIDAD_ODONTOLOGO")
public class EspecialidadOdontologoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column(name = "id")
    private UUID id;
    @Column(name = "nombre", unique = true,  nullable = false)
    private String nombre;
}
