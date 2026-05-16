package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.ReservaRequest;
import com.sgrt.HoteTolimagrande.model.dto.ReservaResponse;
import com.sgrt.HoteTolimagrande.service.ReservaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaServiceImpl implements ReservaService {

    @Override
    public ReservaResponse crearReserva(ReservaRequest request) {
        throw new UnsupportedOperationException("Implementar creación de reserva");
    }

    @Override
    public ReservaResponse actualizarReserva(Long reservaId, ReservaRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de reserva");
    }

    @Override
    public void cancelarReserva(Long reservaId) {
        throw new UnsupportedOperationException("Implementar cancelación de reserva");
    }

    @Override
    public List<ReservaResponse> buscarReservasPorCliente(Long clienteId) {
        throw new UnsupportedOperationException("Implementar historial de reservas por cliente");
    }

    @Override
    public List<ReservaResponse> listarReservasActivas(Long sucursalId) {
        throw new UnsupportedOperationException("Implementar listado de reservas activas");
    }

    @Override
    public List<ReservaResponse> consultarDisponibilidad(Long sucursalId, LocalDate ingreso, LocalDate salida) {
        throw new UnsupportedOperationException("Implementar consulta de disponibilidad");
    }
}
