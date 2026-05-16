package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.PromocionRequest;
import com.sgrt.HoteTolimagrande.model.dto.PromocionResponse;
import com.sgrt.HoteTolimagrande.service.PromocionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/promociones")
@RequiredArgsConstructor
public class PromocionController {

    private final PromocionService promocionService;

    @PostMapping
    public ResponseEntity<PromocionResponse> crearPromocion(@Valid @RequestBody PromocionRequest request) {
        return ResponseEntity.ok(promocionService.crearPromocion(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromocionResponse> actualizarPromocion(@PathVariable Long id, @Valid @RequestBody PromocionRequest request) {
        return ResponseEntity.ok(promocionService.actualizarPromocion(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPromocion(@PathVariable Long id) {
        promocionService.eliminarPromocion(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PromocionResponse>> listarPromociones() {
        return ResponseEntity.ok(promocionService.listarPromociones());
    }
}
