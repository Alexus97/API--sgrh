package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "sucursales")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String direccion;
    private String ciudad;
    private String pais;
    private String telefono;
    private Boolean activa;

    @OneToMany(mappedBy = "sucursal", cascade = CascadeType.ALL)
    private List<Habitacion> habitaciones;

    @OneToMany(mappedBy = "sucursal", cascade = CascadeType.ALL)
    private List<Empleado> empleados;

    @OneToMany(mappedBy = "sucursal", cascade = CascadeType.ALL)
    private List<Reserva> reservas;
}
