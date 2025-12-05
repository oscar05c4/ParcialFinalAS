package com.parcialFinal.parcialfinal.graphql;

import com.parcialFinal.parcialfinal.model.Inventario;
import com.parcialFinal.parcialfinal.service.InventarioService;
import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class AlmacenQueryResolver {

    private final InventarioService inventarioService;

    public AlmacenQueryResolver(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @QueryMapping
    public List<Inventario> inventarioPorSede(@Argument String almacenId) {
        // Delega la consulta al servicio
        return inventarioService.obtenerInventarioPorSede(almacenId);
    }
}