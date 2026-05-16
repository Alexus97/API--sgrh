package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.SucursalRequest;
import com.sgrt.HoteTolimagrande.model.dto.SucursalResponse;
import com.sgrt.HoteTolimagrande.service.SucursalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
@RequiredArgsConstructor
public class SucursalController {

    private final SucursalService sucursalService;

    @PostMapping
    public ResponseEntity<SucursalResponse> crearSucursal(@Valid @RequestBody SucursalRequest request) {
        return ResponseEntity.ok(sucursalService.crearSucursal(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalResponse> actualizarSucursal(@PathVariable Long id, @Valid @RequestBody SucursalRequest request) {
        return ResponseEntity.ok(sucursalService.actualizarSucursal(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSucursal(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<SucursalResponse>> listarSucursales() {
        return ResponseEntity.ok(sucursalService.listarSucursales());
    }
}
