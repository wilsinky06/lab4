package com.example.demo.data;

import com.example.demo.logic.Documento;
import com.example.demo.logic.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentoRepository extends JpaRepository<Documento, String> {

    // Busca documentos por tipo — no es @Id, entonces necesitamos este metodo
    // Spring genera: SELECT * FROM Documento WHERE tipo = ?
    List<Documento> findByTipo(Tipo tipo);
}