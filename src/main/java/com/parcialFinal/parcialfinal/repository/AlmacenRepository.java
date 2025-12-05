package com.parcialFinal.parcialfinal.repository;

import com.parcialFinal.parcialfinal.model.Almacen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AlmacenRepository extends JpaRepository<Almacen, Long> {
    Optional<Almacen> findByNombre(String nombre);
}