package com.parcialFinal.parcialfinal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "inventario",
        // Se implementa la restricción UNIQUE compuesta del SQL
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"almacen_id", "producto_id"})
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Se cambia el nombre de la propiedad para que coincida con la columna SQL
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    // Relación Many-to-One con Producto (mapeando a producto_id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    // Relación Many-to-One con Almacen (mapeando a almacen_id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "almacen_id", nullable = false)
    private Almacen almacen;
}