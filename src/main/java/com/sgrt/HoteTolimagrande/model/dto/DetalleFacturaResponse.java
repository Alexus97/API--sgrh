package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;

public record DetalleFacturaResponse(
        Long id,
        String descripcion,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal total
) {}
