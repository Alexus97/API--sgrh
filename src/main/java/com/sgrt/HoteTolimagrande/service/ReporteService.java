package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.ReporteResponse;
import java.time.LocalDate;
import java.util.List;

public interface ReporteService {
    ReporteResponse generarReporteOperativo(Long sucursalId, LocalDate desde, LocalDate hasta);
    ReporteResponse generarReporteFinanciero(Long sucursalId, LocalDate desde, LocalDate hasta);
    List<ReporteResponse> listarMetricasAdministrativas(Long sucursalId);
}
