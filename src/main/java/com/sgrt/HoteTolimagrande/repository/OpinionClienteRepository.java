package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.OpinionCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OpinionClienteRepository extends JpaRepository<OpinionCliente, Long> {
    List<OpinionCliente> findByClienteId(Long clienteId);
}
