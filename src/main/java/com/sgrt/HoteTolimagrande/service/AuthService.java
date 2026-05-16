package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.AuthRequest;
import com.sgrt.HoteTolimagrande.model.dto.AuthResponse;

public interface AuthService {
    AuthResponse iniciarSesion(AuthRequest request);
}
