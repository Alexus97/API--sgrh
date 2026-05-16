package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.ServicioRequest;
import com.sgrt.HoteTolimagrande.model.dto.ServicioResponse;
import java.util.List;

public interface ServicioService {
    ServicioResponse crearServicio(ServicioRequest request);
    ServicioResponse actualizarServicio(Long servicioId, ServicioRequest request);
    void eliminarServicio(Long servicioId);
    List<ServicioResponse> listarServiciosActivos();
}
