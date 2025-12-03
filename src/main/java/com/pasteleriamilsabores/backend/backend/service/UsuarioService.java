package com.pasteleriamilsabores.backend.backend.service;

import com.pasteleriamilsabores.backend.backend.model.Usuario;
import com.pasteleriamilsabores.backend.backend.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // --------------------------------
    // REGISTRO DE USUARIO
    // --------------------------------
    public Usuario registrarUsuario(Usuario usuario) {

        Optional<Usuario> existe = usuarioRepository.findByCorreo(usuario.getCorreo());
        if (existe.isPresent()) {
            throw new RuntimeException("El correo ya existe");
        }

        // ✔ Si no manda tipo desde el front, será cliente
        if (usuario.getTipo() == null || usuario.getTipo().isBlank()) {
            usuario.setTipo("cliente");
        }

        // ✔ Cálculo del descuento por edad
        if (usuario.getEdad() != null && usuario.getEdad() >= 50) {
            usuario.setDescuento(50); // 50% de descuento
        } else {
            usuario.setDescuento(0);
        }

        return usuarioRepository.save(usuario);
    }

    // --------------------------------
    // LOGIN
    // --------------------------------
    public Usuario login(String correo, String password) {
        Optional<Usuario> usuario = usuarioRepository.findByCorreo(correo);

        if (usuario.isPresent() && usuario.get().getPassword().equals(password)) {
            return usuario.get(); // debe incluir tipo, edad, descuento
        }

        return null;
    }
}