package com.ug.ec.controller.views;

import com.ug.ec.dto.receta.RecetaDto;
import com.ug.ec.service.RecetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/recetas")
public class RecetaViewController {

    @Autowired
    private RecetaService recetaService;

    @GetMapping("/formReceta")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formreceta");
        model.addAttribute("title", "Formulario de Recetas");
        model.addAttribute("headerTitle", "Gestionar Recetas");
        model.addAttribute("content", "/receta/formReceta :: content");
        return "layout";
    }

    @GetMapping("/listreceta")
    public String getAllRecetas(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "recetalist");
        model.addAttribute("title", "Receta");
        model.addAttribute("headerTitle", "Consultar Receta");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID","ID Paciente", "Observaciones", "Indicaciones", "Fecha de Creación", "Fecha de Modificación");

        // Obtener datos del API
        List<RecetaDto> recetas = recetaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", recetas);

        return "layout";
    }
}
