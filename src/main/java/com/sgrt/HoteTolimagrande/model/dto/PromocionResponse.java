package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PromocionResponse(
        Long id,
        String codigo,
        String descripcion,
        BigDecimal porcentajeDescuento,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        Boolean activa
) {}
