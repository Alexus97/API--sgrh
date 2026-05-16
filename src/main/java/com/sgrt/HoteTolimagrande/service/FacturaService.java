package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.FacturaResponse;
import java.util.List;

public interface FacturaService {
    FacturaResponse generarFactura(Long reservaId);
    FacturaResponse obtenerFactura(Long facturaId);
    List<FacturaResponse> listarFacturasPorCliente(Long clienteId);
}
