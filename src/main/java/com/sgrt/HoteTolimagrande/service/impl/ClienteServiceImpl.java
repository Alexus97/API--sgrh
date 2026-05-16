package com.sgrt.HoteTolimagrande.service.impl;

import com.sgrt.HoteTolimagrande.model.dto.ClienteRequest;
import com.sgrt.HoteTolimagrande.model.dto.ClienteResponse;
import com.sgrt.HoteTolimagrande.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    @Override
    public ClienteResponse registrarCliente(ClienteRequest request) {
        throw new UnsupportedOperationException("Implementar registro de cliente");
    }

    @Override
    public ClienteResponse obtenerCliente(Long clienteId) {
        throw new UnsupportedOperationException("Implementar obtención de cliente");
    }

    @Override
    public java.util.List<ClienteResponse> listarClientes() {
        throw new UnsupportedOperationException("Implementar listado de clientes");
    }
}
