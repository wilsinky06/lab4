package com.example.demo.data;

import com.example.demo.logic.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoRepository extends JpaRepository<Tipo, String> {
    // Solo usamos findAll() para llenar el dropdown — ya existe gratis
}