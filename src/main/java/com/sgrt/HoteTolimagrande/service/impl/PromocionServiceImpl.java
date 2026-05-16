package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.PromocionRequest;
import com.sgrt.HoteTolimagrande.model.dto.PromocionResponse;
import com.sgrt.HoteTolimagrande.service.PromocionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PromocionServiceImpl implements PromocionService {

    @Override
    public PromocionResponse crearPromocion(PromocionRequest request) {
        throw new UnsupportedOperationException("Implementar creación de promoción");
    }

    @Override
    public PromocionResponse actualizarPromocion(Long promocionId, PromocionRequest request) {
        throw new UnsupportedOperationException("Implementar actualización de promoción");
    }

    @Override
    public void eliminarPromocion(Long promocionId) {
        throw new UnsupportedOperationException("Implementar eliminación de promoción");
    }

    @Override
    public List<PromocionResponse> listarPromociones() {
        throw new UnsupportedOperationException("Implementar listado de promociones");
    }
}
