package com.sgrt.HoteTolimagrande.service;

import com.sgrt.HoteTolimagrande.model.dto.ClienteRequest;
import com.sgrt.HoteTolimagrande.model.dto.ClienteResponse;
import java.util.List;

public interface ClienteService {
    ClienteResponse registrarCliente(ClienteRequest request);
    ClienteResponse obtenerCliente(Long clienteId);
    List<ClienteResponse> listarClientes();
}
