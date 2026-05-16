package com.sgrt.HoteTolimagrande.controller;

import com.sgrt.HoteTolimagrande.model.dto.ReporteResponse;
import com.sgrt.HoteTolimagrande.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService reporteService;

    @GetMapping("/operativo")
    public ResponseEntity<ReporteResponse> reporteOperativo(
            @RequestParam Long sucursalId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
        return ResponseEntity.ok(reporteService.generarReporteOperativo(sucursalId, desde, hasta));
    }

    @GetMapping("/financiero")
    public ResponseEntity<ReporteResponse> reporteFinanciero(
            @RequestParam Long sucursalId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
        return ResponseEntity.ok(reporteService.generarReporteFinanciero(sucursalId, desde, hasta));
    }

    @GetMapping("/metricas")
    public ResponseEntity<List<ReporteResponse>> metricasAdministrativas(@RequestParam Long sucursalId) {
        return ResponseEntity.ok(reporteService.listarMetricasAdministrativas(sucursalId));
    }
}
