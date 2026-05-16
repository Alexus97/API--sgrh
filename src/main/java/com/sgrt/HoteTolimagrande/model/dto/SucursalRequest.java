package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotBlank;

public record SucursalRequest(
        @NotBlank String nombre,
        @NotBlank String direccion,
        @NotBlank String ciudad,
        @NotBlank String pais,
        @NotBlank String telefono,
        Boolean activa
) {}
