package com.sgrt.HoteTolimagrande.model.dto;

public record EmpleadoResponse(
        Long id,
        String nombre,
        String apellido,
        String documento,
        String correo,
        String telefono,
        String usuario,
        Long sucursalId,
        Boolean activo
) {}
