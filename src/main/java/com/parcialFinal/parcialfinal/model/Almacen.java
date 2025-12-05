package com.parcialFinal.parcialfinal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "almacenes") // Coincide con el nombre de la tabla SQL
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Se mantiene la unicidad a nivel de JPA, aunque ya está en SQL
    @Column(nullable = false, unique = true)
    private String nombre;

    private String direccion;

    // NOTA: Para PostgreSQL, JpaRepository maneja automáticamente BIGSERIAL.
}