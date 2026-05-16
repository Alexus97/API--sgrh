package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "empleados")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String documento;
    private String correo;
    private String telefono;
    private String usuario;
    private String password;
    private Boolean activo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id")
    private Sucursal sucursal;

    @OneToMany(mappedBy = "empleado", cascade = CascadeType.ALL)
    private List<AsignacionRol> roles;

    @OneToMany(mappedBy = "empleado", cascade = CascadeType.ALL)
    private List<CheckIn> checkIns;

    @OneToMany(mappedBy = "empleado", cascade = CascadeType.ALL)
    private List<CheckOut> checkOuts;
}
