package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.HabitacionRequest;
import com.sgrt.HoteTolimagrande.model.dto.HabitacionResponse;
import com.sgrt.HoteTolimagrande.service.HabitacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
@RequiredArgsConstructor
public class HabitacionController {

    private final HabitacionService habitacionService;

    @PostMapping
    public ResponseEntity<HabitacionResponse> crearHabitacion(@Valid @RequestBody HabitacionRequest request) {
        return ResponseEntity.ok(habitacionService.crearHabitacion(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HabitacionResponse> actualizarHabitacion(@PathVariable Long id, @Valid @RequestBody HabitacionRequest request) {
        return ResponseEntity.ok(habitacionService.actualizarHabitacion(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHabitacion(@PathVariable Long id) {
        habitacionService.eliminarHabitacion(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<HabitacionResponse>> listarDisponibles(@RequestParam Long sucursalId) {
        return ResponseEntity.ok(habitacionService.listarHabitacionesDisponibles(sucursalId));
    }
}
