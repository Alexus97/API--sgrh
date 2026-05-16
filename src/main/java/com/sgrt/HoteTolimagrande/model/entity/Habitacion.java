package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "habitaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String descripcion;
    private Boolean disponible;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_habitacion_id")
    private TipoHabitacion tipoHabitacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id")
    private Sucursal sucursal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado_id")
    private Estado estado;

    @OneToMany(mappedBy = "habitacion", cascade = CascadeType.ALL)
    private List<ReservaHabitacion> reservaHabitaciones;

    @OneToMany(mappedBy = "habitacion", cascade = CascadeType.ALL)
    private List<Limpieza> limpiezas;

    @OneToMany(mappedBy = "habitacion", cascade = CascadeType.ALL)
    private List<Mantenimiento> mantenimientos;
}
