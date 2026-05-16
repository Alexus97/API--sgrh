package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.PromocionRequest;
import com.sgrt.HoteTolimagrande.model.dto.PromocionResponse;
import java.util.List;

public interface PromocionService {
    PromocionResponse crearPromocion(PromocionRequest request);
    PromocionResponse actualizarPromocion(Long promocionId, PromocionRequest request);
    void eliminarPromocion(Long promocionId);
    List<PromocionResponse> listarPromociones();
}
