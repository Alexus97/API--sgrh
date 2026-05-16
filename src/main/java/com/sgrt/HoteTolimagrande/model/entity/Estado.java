package com.sgrt.HoteTolimagrande.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estados")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Estado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String codigo;
    private String descripcion;
}
