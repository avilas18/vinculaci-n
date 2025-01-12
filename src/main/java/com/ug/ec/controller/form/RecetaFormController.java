package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RecetaFormController {
    @GetMapping("/receta/formReceta")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formreceta");
        model.addAttribute("title", "Formulario de Recetas");
        model.addAttribute("headerTitle", "Gestionar Recetas");
        model.addAttribute("content", "/receta/formReceta :: content");
        return "layout";
    }
}
