package com.parcialFinal.parcialfinal.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroInput {
    private ProductoInput producto;
    private AlmacenInput almacen;
    private Integer cantidadInicial;
}