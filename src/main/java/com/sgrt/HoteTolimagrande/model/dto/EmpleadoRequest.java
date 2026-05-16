package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmpleadoRequest(
        @NotBlank String nombre,
        @NotBlank String apellido,
        @NotBlank String documento,
        @Email String correo,
        @NotBlank String telefono,
        @NotBlank String usuario,
        @NotBlank String password,
        @NotNull Long sucursalId,
        @NotNull Boolean activo
) {}
