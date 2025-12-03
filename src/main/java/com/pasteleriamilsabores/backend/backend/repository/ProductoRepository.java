package com.pasteleriamilsabores.backend.backend.repository;

import com.pasteleriamilsabores.backend.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar por categoría (Spring crea la consulta automáticamente)
    List<Producto> findByCategoria(String categoria);
}