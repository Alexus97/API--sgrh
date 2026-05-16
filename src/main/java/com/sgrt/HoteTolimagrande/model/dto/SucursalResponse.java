package com.sgrt.HoteTolimagrande.model.dto;

public record SucursalResponse(
        Long id,
        String nombre,
        String direccion,
        String ciudad,
        String pais,
        String telefono,
        Boolean activa
) {}
