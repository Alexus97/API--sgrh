package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    List<Servicio> findByActivoTrue();
}
