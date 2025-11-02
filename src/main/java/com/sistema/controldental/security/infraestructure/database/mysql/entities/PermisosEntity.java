package com.sistema.controldental.security.infraestructure.database.mysql.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Getter
@Setter
@Table (name = "PERMISOS")
public class PermisosEntity {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column (name = "id")
    private UUID id;
    @NotBlank
    @NotNull
    @Column (name = "nombre")
    private String nombre;
    @NotNull
    @NotBlank
    @Column (name = "descripcion")
    private String descripcion;
}
