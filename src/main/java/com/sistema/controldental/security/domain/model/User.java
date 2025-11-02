package com.sistema.controldental.security.domain.model;

import com.sistema.controldental.security.domain.model.enumValidator.EstadosEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import jakarta.validation.constraints.NotNull;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class User implements UserDetails {
    @NotNull(message = "{user.id.notnull}")
    private String id;
    @NotBlank(message = "{user.nombre.notblank}")
    @Size(min = 3, max = 50, message = "{user.nombre.size}")
    private String nombre;
    @NotBlank (message = "{user.email.notnull}")
    @Email (message = "{user.email.validation}")
    private String email;
    @NotBlank(message = "{user.password.notblank}")
    private String hashPassword;
    private String imagen;
    @NotNull(message = "{user.estado.notnull}")
    private EstadoUsuario estado;
    @NotNull(message = "{user.rol.notnull}")
    private Roles rol;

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
        return !EstadosEnum.EXPIRADO.getValue().equals(estado.getDescripcion());
    }

    @Override
    public boolean isAccountNonLocked() {
        return !EstadosEnum.BLOQUEADO.getValue().equals(estado.getDescripcion());
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return !EstadosEnum.CREDENCIALES_EXPIRADAS.getValue().equals(estado.getDescripcion());
    }

    @Override
    public boolean isEnabled() {
        return EstadosEnum.ACTIVO.getValue().equals(estado.getDescripcion());
    }

}
