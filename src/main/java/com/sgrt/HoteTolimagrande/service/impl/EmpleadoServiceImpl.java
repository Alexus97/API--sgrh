package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.EmpleadoRequest;
import com.sgrt.HoteTolimagrande.model.dto.EmpleadoResponse;
import com.sgrt.HoteTolimagrande.service.EmpleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoServiceImpl implements EmpleadoService {

    @Override
    public EmpleadoResponse crearEmpleado(EmpleadoRequest request) {
        throw new UnsupportedOperationException("Implementar creación de empleado");
    }

    @Override
    public EmpleadoResponse actualizarEmpleado(Long empleadoId, EmpleadoRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de empleado");
    }

    @Override
    public void eliminarEmpleado(Long empleadoId) {
        throw new UnsupportedOperationException("Implementar eliminación de empleado");
    }

    @Override
    public List<EmpleadoResponse> listarEmpleados() {
        throw new UnsupportedOperationException("Implementar listado de empleados");
    }
}
