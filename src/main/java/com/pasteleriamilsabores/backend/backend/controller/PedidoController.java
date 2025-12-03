package com.pasteleriamilsabores.backend.backend.controller;

import com.pasteleriamilsabores.backend.backend.model.Pedido;
import com.pasteleriamilsabores.backend.backend.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "http://localhost:3000")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    // 🔹 LISTAR TODOS LOS PEDIDOS (para el admin)
    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // 🔹 CREAR PEDIDO (desde el carrito)
    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        // setear valores por defecto si no vienen
        if (pedido.getFecha() == null) {
            pedido.setFecha(LocalDateTime.now());
        }
        if (pedido.getEstado() == null || pedido.getEstado().isBlank()) {
            pedido.setEstado("PENDIENTE");
        }
        if (pedido.getDescuentoAplicado() == null) {
            pedido.setDescuentoAplicado(0);
        }
        return pedidoRepository.save(pedido);
    }

    // 🔹 ELIMINAR PEDIDO
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pedidoRepository.deleteById(id);
    }
}