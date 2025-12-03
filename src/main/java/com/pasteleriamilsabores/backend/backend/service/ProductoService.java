package com.pasteleriamilsabores.backend.backend.service;

import com.pasteleriamilsabores.backend.backend.model.Producto;
import com.pasteleriamilsabores.backend.backend.repository.ProductoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // 🔹 Obtener todos los productos
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    // 🔹 Obtener producto por ID
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con ID " + id + " no existe"));
    }

    // 🔹 Crear producto
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // 🔹 Guardar varios productos (si se necesitan de prueba)
    public void guardarVarios(List<Producto> productos) {
        productoRepository.saveAll(productos);
    }

    // 🔹 Actualizar producto
    public Producto actualizarProducto(Long id, Producto productoNuevo) {

        // Buscar el existente (si no existe lanza excepción)
        Producto existente = obtenerPorId(id);

        // Actualizar campos
        existente.setNombre(productoNuevo.getNombre());
        existente.setPrecio(productoNuevo.getPrecio());
        existente.setCategoria(productoNuevo.getCategoria());
        existente.setDescripcion(productoNuevo.getDescripcion());
        existente.setImagen(productoNuevo.getImagen());

        // Guardar cambios
        return productoRepository.save(existente);
    }

    // 🔹 Eliminar producto
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: el producto con ID " + id + " no existe");
        }
        productoRepository.deleteById(id);
    }
}