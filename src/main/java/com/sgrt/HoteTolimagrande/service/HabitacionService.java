package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.HabitacionRequest;
import com.sgrt.HoteTolimagrande.model.dto.HabitacionResponse;
import java.util.List;

public interface HabitacionService {
    HabitacionResponse crearHabitacion(HabitacionRequest request);
    HabitacionResponse actualizarHabitacion(Long habitacionId, HabitacionRequest request);
    void eliminarHabitacion(Long habitacionId);
    List<HabitacionResponse> listarHabitacionesDisponibles(Long sucursalId);
}
