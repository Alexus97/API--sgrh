package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.FacturaResponse;
import com.sgrt.HoteTolimagrande.service.FacturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaServiceImpl implements FacturaService {

    @Override
    public FacturaResponse generarFactura(Long reservaId) {
        throw new UnsupportedOperationException("Implementar generación de factura");
    }

    @Override
    public FacturaResponse obtenerFactura(Long facturaId) {
        throw new UnsupportedOperationException("Implementar consulta de factura");
    }

    @Override
    public List<FacturaResponse> listarFacturasPorCliente(Long clienteId) {
        throw new UnsupportedOperationException("Implementar listado de facturas por cliente");
    }
}
