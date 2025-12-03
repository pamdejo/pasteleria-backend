package com.pasteleriamilsabores.backend.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true)
    private String correo;

    private String password;

    private Integer edad;        // ✔ necesario para calcular descuento
    private Integer descuento;   // ✔ valor expresado en %

    private String tipo;         // cliente / admin
}