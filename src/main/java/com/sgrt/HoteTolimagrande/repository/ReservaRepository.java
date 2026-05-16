package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Reserva;
import com.sgrt.HoteTolimagrande.model.entity.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByClienteId(Long clienteId);
    List<Reserva> findBySucursalAndActivaTrue(Sucursal sucursal);
    List<Reserva> findByFechaIngresoBetween(LocalDate inicio, LocalDate fin);
}
