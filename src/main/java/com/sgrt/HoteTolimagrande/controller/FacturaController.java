package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.FacturaResponse;
import com.sgrt.HoteTolimagrande.service.FacturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    @PostMapping("/generar/{reservaId}")
    public ResponseEntity<FacturaResponse> generarFactura(@PathVariable Long reservaId) {
        return ResponseEntity.ok(facturaService.generarFactura(reservaId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponse> obtenerFactura(@PathVariable Long id) {
        return ResponseEntity.ok(facturaService.obtenerFactura(id));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<FacturaResponse>> listarFacturasPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(facturaService.listarFacturasPorCliente(clienteId));
    }
}
