package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.EmpleadoRequest;
import com.sgrt.HoteTolimagrande.model.dto.EmpleadoResponse;
import java.util.List;

public interface EmpleadoService {
    EmpleadoResponse crearEmpleado(EmpleadoRequest request);
    EmpleadoResponse actualizarEmpleado(Long empleadoId, EmpleadoRequest request);
    void eliminarEmpleado(Long empleadoId);
    List<EmpleadoResponse> listarEmpleados();
}
