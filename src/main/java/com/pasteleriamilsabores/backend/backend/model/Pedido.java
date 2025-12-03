package com.pasteleriamilsabores.backend.backend.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreCliente;
    private String correoCliente;

    private Double total;

    private Integer descuentoAplicado; // % de descuento usado

    private String estado; // Ej: "PENDIENTE", "PAGADO", "ENVIADO"

    private LocalDateTime fecha; // fecha del pedido

    @Column(columnDefinition = "TEXT")
    private String detalle; // JSON con los productos del carrito
}