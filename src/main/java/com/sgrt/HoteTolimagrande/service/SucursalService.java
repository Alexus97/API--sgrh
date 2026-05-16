package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.SucursalRequest;
import com.sgrt.HoteTolimagrande.model.dto.SucursalResponse;
import java.util.List;

public interface SucursalService {
    SucursalResponse crearSucursal(SucursalRequest request);
    SucursalResponse actualizarSucursal(Long sucursalId, SucursalRequest request);
    void eliminarSucursal(Long sucursalId);
    List<SucursalResponse> listarSucursales();
}
