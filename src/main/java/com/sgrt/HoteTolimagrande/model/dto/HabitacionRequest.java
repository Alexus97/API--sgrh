package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record HabitacionRequest(
        @NotBlank String numero,
        String descripcion,
        @NotNull Long tipoHabitacionId,
        @NotNull Long sucursalId,
        @NotNull Boolean disponible,
        @NotNull Long estadoId
) {}
