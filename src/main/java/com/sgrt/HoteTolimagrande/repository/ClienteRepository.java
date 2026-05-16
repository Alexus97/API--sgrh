package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByUsuario(String usuario);
    Optional<Cliente> findByEmail(String email);
}
