package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.ReservaRequest;
import com.sgrt.HoteTolimagrande.model.dto.ReservaResponse;
import java.time.LocalDate;
import java.util.List;

public interface ReservaService {
    ReservaResponse crearReserva(ReservaRequest request);
    ReservaResponse actualizarReserva(Long reservaId, ReservaRequest request);
    void cancelarReserva(Long reservaId);
    List<ReservaResponse> buscarReservasPorCliente(Long clienteId);
    List<ReservaResponse> listarReservasActivas(Long sucursalId);
    List<ReservaResponse> consultarDisponibilidad(Long sucursalId, LocalDate ingreso, LocalDate salida);
}
