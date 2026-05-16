package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Habitacion;
import com.sgrt.HoteTolimagrande.model.entity.Sucursal;
import com.sgrt.HoteTolimagrande.model.entity.TipoHabitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    List<Habitacion> findBySucursalAndDisponibleTrue(Sucursal sucursal);
    List<Habitacion> findByTipoHabitacion(TipoHabitacion tipoHabitacion);
}
