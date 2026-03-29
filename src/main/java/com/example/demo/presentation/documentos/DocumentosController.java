package com.example.demo.presentation.documentos;

import com.example.demo.logic.Service;
import com.example.demo.logic.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/presentation/documentos")
@SessionAttributes({"tipoSeleccionado"})
public class DocumentosController {

    @Autowired
    private Service service;

    @ModelAttribute("tipoSeleccionado")
    public String tipoSeleccionado() { return ""; }

    @GetMapping("/show")
    public String show(Model model,
                       @ModelAttribute("tipoSeleccionado") String tipoId,
                       @AuthenticationPrincipal(expression = "usuario") Usuario usuario) {
        model.addAttribute("tipos", service.tiposAll());
        if (tipoId != null && !tipoId.isEmpty()) {
            model.addAttribute("documentosList", service.documentosByTipo(tipoId));
        }
        model.addAttribute("misDocumentos", service.misDocumentos(usuario.getId()));
        model.addAttribute("usuario", usuario);
        model.addAttribute("totalGeneral", service.totalMisDocumentos(usuario.getId()));
        return "presentation/documentos/View";
    }

    @PostMapping("/filtrar")
    public String filtrar(@RequestParam String tipoId, Model model) {
        model.addAttribute("tipoSeleccionado", tipoId);
        return "redirect:/presentation/documentos/show";
    }

    @GetMapping("/agregar/{docId}")
    public String agregar(@PathVariable String docId,
                          @AuthenticationPrincipal(expression = "usuario") Usuario usuario) {
        service.agregarDocumento(usuario.getId(), docId);
        return "redirect:/presentation/documentos/show";
    }
}