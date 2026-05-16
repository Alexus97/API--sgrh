package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PromocionRequest(
        @NotBlank String codigo,
        String descripcion,
        @NotNull BigDecimal porcentajeDescuento,
        @NotNull LocalDate fechaInicio,
        @NotNull LocalDate fechaFin,
        @NotNull Boolean activa
) {}
