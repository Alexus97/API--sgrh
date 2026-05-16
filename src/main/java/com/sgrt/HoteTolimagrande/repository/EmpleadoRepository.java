package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    Optional<Empleado> findByUsuario(String usuario);
}
