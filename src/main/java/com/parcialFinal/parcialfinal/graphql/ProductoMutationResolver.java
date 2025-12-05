package com.parcialFinal.parcialfinal.graphql;

import com.parcialFinal.parcialfinal.model.Inventario;
import com.parcialFinal.parcialfinal.model.dto.RegistroInput;
import com.parcialFinal.parcialfinal.service.InventarioService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class ProductoMutationResolver {

    private final InventarioService inventarioService;

    public ProductoMutationResolver(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @MutationMapping
    public Inventario registrarProductoEnAlmacen(@Argument RegistroInput input) {
        // Delega el registro al servicio
        return inventarioService.registrarNuevoProducto(input);
    }
}