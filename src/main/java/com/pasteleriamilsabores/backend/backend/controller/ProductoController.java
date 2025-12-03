package com.pasteleriamilsabores.backend.backend.controller;

import com.pasteleriamilsabores.backend.backend.model.Producto;
import com.pasteleriamilsabores.backend.backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // 🔹 LISTAR TODOS
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // 🔹 OBTENER PRODUCTO POR ID
    @GetMapping("/{id}")
    public Producto obtenerProducto(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con ID " + id + " no existe"));
    }

    // 🔹 CREAR PRODUCTO
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        // por si viene con id
        producto.setId(null);
        return productoRepository.save(producto);
    }

    // 🔹 ACTUALIZAR PRODUCTO
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto productoNuevo) {

        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con ID " + id + " no existe"));

        existente.setNombre(productoNuevo.getNombre());
        existente.setPrecio(productoNuevo.getPrecio());
        existente.setCategoria(productoNuevo.getCategoria());
        existente.setDescripcion(productoNuevo.getDescripcion());
        existente.setImagen(productoNuevo.getImagen());

        return productoRepository.save(existente);
    }

    // 🔹 ELIMINAR PRODUCTO
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: el producto con ID " + id + " no existe");
        }
        productoRepository.deleteById(id);
    }
}