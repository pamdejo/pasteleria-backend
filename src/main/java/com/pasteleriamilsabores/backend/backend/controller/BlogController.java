package com.pasteleriamilsabores.backend.backend.controller;

import com.pasteleriamilsabores.backend.backend.model.Blog;
import com.pasteleriamilsabores.backend.backend.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blog")
@CrossOrigin(origins = "http://localhost:3000")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping
    public List<Blog> listar() {
        return blogService.listar();
    }

    @PostMapping
    public Blog crear(@RequestBody Blog blog) {
        return blogService.guardar(blog);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        blogService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}