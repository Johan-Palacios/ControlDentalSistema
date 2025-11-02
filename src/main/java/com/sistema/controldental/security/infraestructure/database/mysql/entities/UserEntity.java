package com.sistema.controldental.security.infraestructure.database.mysql.entities;

import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(name = "USUARIO")
public class UserEntity implements UserDetails {
    @Id
    @GeneratedValue( strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.BINARY)
    @Column(name = "id")
    private UUID id;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "nombre")
    private String nombre;
    @Column (name = "hashPassword")
    private String hashPassword;
    @Column (name = "imagen")
    private String imagen;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado", referencedColumnName = "id")
    private EstadoUsuarioEntity estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rol")
    private RolesEntity rol;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<RefreshTokenEntity> refreshTokens = new ArrayList<>();

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(rol);
    }

    @Override
    public String getPassword() {
        return hashPassword;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return !EstadosEnum.EXPIRADO.name().equals(estado.getDescripcion());
    }

    @Override
    public boolean isAccountNonLocked() {
        return !EstadosEnum.BLOQUEADO.name().equals(estado.getDescripcion());
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return !EstadosEnum.CREDENCIALES_EXPIRADAS.name().equals(estado.getDescripcion());
    }

    @Override
    public boolean isEnabled() {
        return EstadosEnum.ACTIVO.name().equals(estado.getDescripcion());
    }

}
