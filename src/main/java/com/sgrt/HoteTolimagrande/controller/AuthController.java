package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.AuthRequest;
import com.sgrt.HoteTolimagrande.model.dto.AuthResponse;
import com.sgrt.HoteTolimagrande.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        var response = authService.iniciarSesion(request);
        return ResponseEntity.ok(response);
    }
}
