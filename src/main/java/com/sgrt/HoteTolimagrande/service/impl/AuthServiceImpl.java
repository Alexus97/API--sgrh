package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.AuthRequest;
import com.sgrt.HoteTolimagrande.model.dto.AuthResponse;
import com.sgrt.HoteTolimagrande.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse iniciarSesion(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.usuario(), request.password())
        );

        var username = authentication.getName();
        var roles = authentication.getAuthorities().stream()
                .map(Object::toString)
                .toList();
        var token = "Bearer " + username + ":" + System.currentTimeMillis();

        return new AuthResponse(token, username, roles);
    }
}
