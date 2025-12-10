package com.pasteleriamilsabores.backend.backend.service;

import com.pasteleriamilsabores.backend.backend.model.Blog;
import com.pasteleriamilsabores.backend.backend.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public List<Blog> listar() {
        return blogRepository.findAll();
    }

    public Blog guardar(Blog blog) {
        return blogRepository.save(blog);
    }

    public void eliminar(Long id) {
        blogRepository.deleteById(id);
    }
}