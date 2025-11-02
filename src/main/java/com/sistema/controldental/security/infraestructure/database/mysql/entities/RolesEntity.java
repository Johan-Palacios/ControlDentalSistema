package com.sistema.controldental.security.infraestructure.database.mysql.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Getter
@Setter
@Table (name = "ROL_USUARIO")
public class RolesEntity implements GrantedAuthority {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.BINARY)
    private UUID id;
    @NotBlank
    @NotNull
    private String nombre;
    @NotNull
    @NotBlank
    private String descripcion;

    @OneToMany(mappedBy = "rol", fetch = FetchType.LAZY)
    private List<RolPermisoEntity> rolPermisos = new ArrayList<>();

    @OneToMany(mappedBy = "rol", fetch = FetchType.LAZY)
    private List<UserEntity> usuarios = new ArrayList<>();

    @Override
    public String getAuthority() {
        return nombre;
    }
}
