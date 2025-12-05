package com.parcialFinal.parcialfinal.repository;

import com.parcialFinal.parcialfinal.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}