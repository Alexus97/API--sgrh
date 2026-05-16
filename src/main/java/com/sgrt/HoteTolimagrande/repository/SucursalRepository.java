package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {
    List<Sucursal> findByActivaTrue();
}
