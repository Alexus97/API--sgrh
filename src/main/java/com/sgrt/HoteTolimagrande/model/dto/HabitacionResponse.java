package com.sgrt.HoteTolimagrande.model.dto;

public record HabitacionResponse(
        Long id,
        String numero,
        String descripcion,
        Long tipoHabitacionId,
        Long sucursalId,
        Boolean disponible,
        Long estadoId
) {}
