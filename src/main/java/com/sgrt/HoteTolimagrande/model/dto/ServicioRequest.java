package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ServicioRequest(
        @NotBlank String nombre,
        String descripcion,
        @NotNull BigDecimal precio,
        @NotNull Boolean activo
) {}
