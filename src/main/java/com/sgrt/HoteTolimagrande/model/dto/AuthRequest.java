package com.sgrt.HoteTolimagrande.model.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank String usuario,
        @NotBlank String password
) {}
