package com.example.demo.data;

import com.example.demo.logic.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    // findById(username) lo usa Spring Security internamente — ya existe gratis
}