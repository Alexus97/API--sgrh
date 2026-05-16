package com.sgrt.HoteTolimagrande.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ReservaResponse(
        Long id,
        Long clienteId,
        Long sucursalId,
        LocalDate fechaIngreso,
        LocalDate fechaSalida,
        Boolean activa,
        BigDecimal montoTotal,
        String estado,
        List<Long> habitacionIds
) {}
