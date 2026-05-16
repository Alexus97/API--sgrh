package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.entity.Cliente;
import com.sgrt.HoteTolimagrande.model.entity.Empleado;
import com.sgrt.HoteTolimagrande.repository.ClienteRepository;
import com.sgrt.HoteTolimagrande.repository.EmpleadoRepository;
import com.sgrt.HoteTolimagrande.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final EmpleadoRepository empleadoRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var empleado = empleadoRepository.findByUsuario(username);
        if (empleado.isPresent()) {
            return UserPrincipal.ofEmpleado(empleado.get());
        }

        var cliente = clienteRepository.findByUsuario(username);
        if (cliente.isPresent()) {
            return UserPrincipal.ofCliente(cliente.get());
        }

        throw new UsernameNotFoundException("Usuario no encontrado: " + username);
    }
}
