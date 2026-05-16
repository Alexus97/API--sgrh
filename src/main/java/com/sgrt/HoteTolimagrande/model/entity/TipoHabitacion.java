package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "tipos_habitacion")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipoHabitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private Integer capacidad;
    private BigDecimal tarifaBase;

    @OneToMany(mappedBy = "tipoHabitacion", cascade = CascadeType.ALL)
    private List<Habitacion> habitaciones;
}
