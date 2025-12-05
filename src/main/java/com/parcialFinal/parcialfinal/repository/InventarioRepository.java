package com.parcialFinal.parcialfinal.repository;

import com.parcialFinal.parcialfinal.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {

    // Método para la Query: Consulta de Inventario por Sede
    List<Inventario> findByAlmacenId(Long almacenId);
}