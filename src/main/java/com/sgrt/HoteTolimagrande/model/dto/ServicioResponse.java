package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;

public record ServicioResponse(
        Long id,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Boolean activo
) {}
