package com.parcialFinal.parcialfinal.service;

import com.parcialFinal.parcialfinal.model.*;
import com.parcialFinal.parcialfinal.model.dto.RegistroInput;
import com.parcialFinal.parcialfinal.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventarioService {

    private final InventarioRepository inventarioRepository;
    private final AlmacenRepository almacenRepository;
    private final ProductoRepository productoRepository;

    public InventarioService(InventarioRepository inventarioRepository,
                             AlmacenRepository almacenRepository,
                             ProductoRepository productoRepository) {
        this.inventarioRepository = inventarioRepository;
        this.almacenRepository = almacenRepository;
        this.productoRepository = productoRepository;
    }

    // --- Requerimiento 1: Consulta de Inventario por Sede ---
    public List<Inventario> obtenerInventarioPorSede(String almacenIdStr) {
        Long almacenId = Long.parseLong(almacenIdStr);
        return inventarioRepository.findByAlmacenId(almacenId);
    }

    // --- Requerimiento 2: Registro de Productos en el Inventario ---
    @Transactional
    public Inventario registrarNuevoProducto(RegistroInput input) {

        // 1. Manejo del Almacén (Sede)
        Almacen almacen;
        if (input.getAlmacen().getId() != null) {
            almacen = almacenRepository.findById(input.getAlmacen().getId())
                    .orElseThrow(() -> new RuntimeException("Almacén no encontrado con ID: " + input.getAlmacen().getId()));
        } else {
            Optional<Almacen> existingAlmacen = almacenRepository.findByNombre(input.getAlmacen().getNombre());
            if(existingAlmacen.isPresent()){
                almacen = existingAlmacen.get();
            } else {
                almacen = new Almacen(null, input.getAlmacen().getNombre(), input.getAlmacen().getDireccion());
                almacen = almacenRepository.save(almacen);
            }
        }

        // 2. Creación y Persistencia del Producto
        Producto nuevoProducto = new Producto(
                null,
                input.getProducto().getNombre(),
                input.getProducto().getDescripcion(),
                input.getProducto().getPrecioUnitario(),
                input.getProducto().getCategoria()
        );
        nuevoProducto = productoRepository.save(nuevoProducto);

        // 3. Creación y Persistencia de la entrada de Inventario
        Inventario inventario = new Inventario();
        inventario.setProducto(nuevoProducto);
        inventario.setAlmacen(almacen);
        inventario.setCantidad(input.getCantidadInicial());

        return inventarioRepository.save(inventario);
    }
}