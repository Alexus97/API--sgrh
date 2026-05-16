package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.ServicioRequest;
import com.sgrt.HoteTolimagrande.model.dto.ServicioResponse;
import com.sgrt.HoteTolimagrande.service.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicioServiceImpl implements ServicioService {

    @Override
    public ServicioResponse crearServicio(ServicioRequest request) {
        throw new UnsupportedOperationException("Implementar creación de servicio");
    }

    @Override
    public ServicioResponse actualizarServicio(Long servicioId, ServicioRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de servicio");
    }

    @Override
    public void eliminarServicio(Long servicioId) {
        throw new UnsupportedOperationException("Implementar eliminación de servicio");
    }

    @Override
    public List<ServicioResponse> listarServiciosActivos() {
        throw new UnsupportedOperationException("Implementar listado de servicios activos");
    }
}
