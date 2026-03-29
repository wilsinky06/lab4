package com.example.demo.logic;

import com.example.demo.data.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {

    @Autowired
    private UsuarioRepository usuarios;

    @Autowired
    private TipoRepository tipos;

    @Autowired
    private DocumentoRepository documentos;

    @Autowired
    private LineaRepository lineas;

    // ── TIPOS ─────────────────────────────────────────────────────────────────

    public List<Tipo> tiposAll() {
        return tipos.findAll();
    }

    // ── DOCUMENTOS ────────────────────────────────────────────────────────────

    // Filtra documentos por tipo — recibe el ID del tipo como String
    public List<Documento> documentosByTipo(String tipoId) {
        Tipo tipo = tipos.findById(tipoId)
                .orElseThrow(() -> new IllegalArgumentException("Tipo no existe"));
        return documentos.findByTipo(tipo);
    }

    // ── MIS DOCUMENTOS (LINEAS) ───────────────────────────────────────────────

    // Trae las lineas del usuario — persisten en BD entre sesiones
    public List<Linea> misDocumentos(String usuarioId) {
        Usuario u = usuarios.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));
        return lineas.findByUsuario(u);
    }

    public float totalMisDocumentos(String usuarioId) {
        Usuario u = usuarios.findById(usuarioId).orElseThrow();
        List<Linea> lista = lineas.findByUsuario(u);
        float total = 0;
        for (Linea l : lista) {
            float precio = l.getDocumento().getMonto() + l.getDocumento().getTimbres();
            total += precio * l.getCantidad();
        }
        return total;
    }

    // Regla de negocio clave del examen:
    // Si el documento YA existe en la lista del usuario -> suma 1 a cantidad
    // Si NO existe -> crea una linea nueva con cantidad = 1
    public void agregarDocumento(String usuarioId, String documentoId) {
        Usuario u = usuarios.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));
        Documento d = documentos.findById(documentoId)
                .orElseThrow(() -> new IllegalArgumentException("Documento no existe"));

        Optional<Linea> existente = lineas.findByUsuarioAndDocumento(u, d);

        if (existente.isPresent()) {
            // Ya existe -> solo aumentar cantidad
            Linea l = existente.get();
            l.setCantidad(l.getCantidad() + 1);
            lineas.save(l);
        } else {
            // No existe -> crear nueva linea
            Linea nueva = new Linea();
            nueva.setUsuario(u);
            nueva.setDocumento(d);
            nueva.setCantidad(1);
            lineas.save(nueva);
        }
    }
}