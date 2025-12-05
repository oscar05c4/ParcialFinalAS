package com.parcialFinal.parcialfinal.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoInput {
    private String nombre;
    private String descripcion;
    private Double precioUnitario;
    private String categoria;
}