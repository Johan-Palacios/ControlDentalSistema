package com.sistema.controldental.security.infraestructure.database.mysql.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ROL_PERMISO")
public class RolPermisoEntity {
    @Id
    @GeneratedValue( strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column(name = "id")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRol", nullable = false)
    private RolesEntity rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPermiso", nullable = false)
    private PermisosEntity permiso;
}