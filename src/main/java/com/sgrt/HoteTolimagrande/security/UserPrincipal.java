package com.sgrt.HoteTolimagrande.security;

import com.sgrt.HoteTolimagrande.model.entity.Cliente;
import com.sgrt.HoteTolimagrande.model.entity.Empleado;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public record UserPrincipal(
        Long id,
        String username,
        String password,
        Collection<? extends GrantedAuthority> authorities
) implements UserDetails {

    public static UserPrincipal ofEmpleado(Empleado empleado) {
        var authorities = empleado.getRoles().stream()
                .map(asignacionRol -> new SimpleGrantedAuthority("ROLE_" + asignacionRol.getRol().getNombre()))
                .collect(Collectors.toList());
        return new UserPrincipal(empleado.getId(), empleado.getUsuario(), empleado.getPassword(), authorities);
    }

    public static UserPrincipal ofCliente(Cliente cliente) {
        var authority = new SimpleGrantedAuthority("ROLE_CLIENTE");
        return new UserPrincipal(cliente.getId(), cliente.getUsuario(), cliente.getPassword(), List.of(authority));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
