package com.sgrt.HoteTolimagrande.model.dto;

import java.time.LocalDate;

public record ClienteResponse(
        Long id,
        String nombre,
        String apellido,
        String documento,
        String email,
        String telefono,
        String usuario,
        LocalDate fechaNacimiento
) {}
