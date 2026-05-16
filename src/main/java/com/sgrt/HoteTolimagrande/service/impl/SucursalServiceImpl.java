package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.SucursalRequest;
import com.sgrt.HoteTolimagrande.model.dto.SucursalResponse;
import com.sgrt.HoteTolimagrande.service.SucursalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalServiceImpl implements SucursalService {

    @Override
    public SucursalResponse crearSucursal(SucursalRequest request) {
        throw new UnsupportedOperationException("Implementar creación de sucursal");
    }

    @Override
    public SucursalResponse actualizarSucursal(Long sucursalId, SucursalRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de sucursal");
    }

    @Override
    public void eliminarSucursal(Long sucursalId) {
        throw new UnsupportedOperationException("Implementar eliminación de sucursal");
    }

    @Override
    public List<SucursalResponse> listarSucursales() {
        throw new UnsupportedOperationException("Implementar listado de sucursales");
    }
}
