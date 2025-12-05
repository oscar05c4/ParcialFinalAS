package com.parcialFinal.parcialfinal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "productos") // Coincide con el nombre de la tabla SQL
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) // Restricción UNIQUE en nombre
    private String nombre;

    // Mapea a TEXT en SQL
    private String descripcion;

    // Mapea a DOUBLE PRECISION en SQL
    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    private String categoria;
}