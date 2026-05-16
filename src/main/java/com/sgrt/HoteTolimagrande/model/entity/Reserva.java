package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "reservas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_id")
    private Sucursal sucursal;

    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private LocalDate fechaReserva;
    private Boolean activa;
    private BigDecimal montoTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado_id")
    private Estado estado;

    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL)
    private List<ReservaHabitacion> reservaHabitaciones;

    @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL)
    private List<ConsumoServicio> consumos;

    @OneToOne(mappedBy = "reserva", cascade = CascadeType.ALL)
    private CheckIn checkIn;

    @OneToOne(mappedBy = "reserva", cascade = CascadeType.ALL)
    private CheckOut checkOut;

    @OneToOne(mappedBy = "reserva", cascade = CascadeType.ALL)
    private Pago pago;

    @OneToOne(mappedBy = "reserva", cascade = CascadeType.ALL)
    private Factura factura;
}
