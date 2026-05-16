package com.sgrt.HoteTolimagrande.model.dto;

import java.util.List;

public record AuthResponse(
        String token,
        String usuario,
        List<String> roles
) {}
