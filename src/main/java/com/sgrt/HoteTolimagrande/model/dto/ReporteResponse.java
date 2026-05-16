package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReporteResponse(
        Long sucursalId,
        String sucursalNombre,
        LocalDate periodoInicio,
        LocalDate periodoFin,
        Integer reservasTotales,
        BigDecimal ingresosTotales,
        Integer habitacionesDisponibles,
        Integer consumosRegistrados
) {}
