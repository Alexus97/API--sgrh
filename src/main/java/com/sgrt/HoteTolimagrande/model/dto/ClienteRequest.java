package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record ClienteRequest(
        @NotBlank String nombre,
        @NotBlank String apellido,
        @NotBlank String documento,
        @Email String email,
        @NotBlank String telefono,
        @NotBlank String usuario,
        @NotBlank String password,
        LocalDate fechaNacimiento
) {}
