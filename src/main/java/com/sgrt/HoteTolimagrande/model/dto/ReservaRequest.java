package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public record ReservaRequest(
        @NotNull Long clienteId,
        @NotNull Long sucursalId,
        @NotNull LocalDate fechaIngreso,
        @NotNull LocalDate fechaSalida,
        List<Long> habitacionIds,
        Long promocionId
) {}
