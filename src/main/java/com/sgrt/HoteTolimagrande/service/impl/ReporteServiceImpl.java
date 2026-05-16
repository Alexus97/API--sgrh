package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.ReporteResponse;
import com.sgrt.HoteTolimagrande.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteServiceImpl implements ReporteService {

    @Override
    public ReporteResponse generarReporteOperativo(Long sucursalId, LocalDate desde, LocalDate hasta) {
        throw new UnsupportedOperationException("Implementar reporte operativo");
    }

    @Override
    public ReporteResponse generarReporteFinanciero(Long sucursalId, LocalDate desde, LocalDate hasta) {
        throw new UnsupportedOperationException("Implementar reporte financiero");
    }

    @Override
    public List<ReporteResponse> listarMetricasAdministrativas(Long sucursalId) {
        throw new UnsupportedOperationException("Implementar métricas administrativas");
    }
}
