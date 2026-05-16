package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "servicios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Boolean activo;

    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL)
    private List<ServicioPromocion> promociones;

    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL)
    private List<ConsumoServicio> consumos;
}
