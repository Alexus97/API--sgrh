package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.ServicioRequest;
import com.sgrt.HoteTolimagrande.model.dto.ServicioResponse;
import com.sgrt.HoteTolimagrande.service.ServicioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    @PostMapping
    public ResponseEntity<ServicioResponse> crearServicio(@Valid @RequestBody ServicioRequest request) {
        return ResponseEntity.ok(servicioService.crearServicio(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioResponse> actualizarServicio(@PathVariable Long id, @Valid @RequestBody ServicioRequest request) {
        return ResponseEntity.ok(servicioService.actualizarServicio(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarServicio(@PathVariable Long id) {
        servicioService.eliminarServicio(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ServicioResponse>> listarServicios() {
        return ResponseEntity.ok(servicioService.listarServiciosActivos());
    }
}
