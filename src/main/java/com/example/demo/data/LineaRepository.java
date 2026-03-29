package com.example.demo.data;

import com.example.demo.logic.Documento;
import com.example.demo.logic.Linea;
import com.example.demo.logic.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LineaRepository extends JpaRepository<Linea, Integer> {

    // Trae MIS DOCUMENTOS de un usuario especifico
    // Spring genera: SELECT * FROM Linea WHERE usuario = ?
    List<Linea> findByUsuario(Usuario usuario);

    // Verifica si ya existe una linea para ese usuario+documento
    // Si existe -> suma cantidad. Si no -> crea nueva linea
    // Spring genera: SELECT * FROM Linea WHERE usuario = ? AND documento = ?
    Optional<Linea> findByUsuarioAndDocumento(Usuario usuario, Documento documento);
}