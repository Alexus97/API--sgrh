package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record FacturaResponse(
        Long id,
        Long reservaId,
        Long clienteId,
        String numeroFactura,
        LocalDate fechaEmision,
        BigDecimal subtotal,
        BigDecimal impuestos,
        BigDecimal total,
        List<DetalleFacturaResponse> detalles
) {}
