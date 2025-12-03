package com.pasteleriamilsabores.backend.backend.repository;

import com.pasteleriamilsabores.backend.backend.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}