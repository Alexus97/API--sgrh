package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.HabitacionRequest;
import com.sgrt.HoteTolimagrande.model.dto.HabitacionResponse;
import com.sgrt.HoteTolimagrande.service.HabitacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitacionServiceImpl implements HabitacionService {

    @Override
    public HabitacionResponse crearHabitacion(HabitacionRequest request) {
        throw new UnsupportedOperationException("Implementar creación de habitación");
    }

    @Override
    public HabitacionResponse actualizarHabitacion(Long habitacionId, HabitacionRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de habitación");
    }

    @Override
    public void eliminarHabitacion(Long habitacionId) {
        throw new UnsupportedOperationException("Implementar eliminación de habitación");
    }

    @Override
    public List<HabitacionResponse> listarHabitacionesDisponibles(Long sucursalId) {
        throw new UnsupportedOperationException("Implementar listado de habitaciones disponibles");
    }
}
