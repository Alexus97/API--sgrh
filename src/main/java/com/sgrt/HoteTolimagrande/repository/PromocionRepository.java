package com.sgrt.HoteTolimagrande.repository;

import com.sgrt.HoteTolimagrande.model.entity.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {
    List<Promocion> findByActivaTrue();
}
