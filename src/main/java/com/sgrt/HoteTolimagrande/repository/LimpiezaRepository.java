package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Limpieza;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LimpiezaRepository extends JpaRepository<Limpieza, Long> {
    List<Limpieza> findByEstadoLimpieza(String estadoLimpieza);
}
