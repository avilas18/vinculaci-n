package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class CatalogoFormController {
    @GetMapping("/catalogo/formCatalogo")
    public String formCatalogo(Model model) {
        model.addAttribute("tipo", "formcatalogo");
        model.addAttribute("title", "Formulario de Catalogo");
        model.addAttribute("headerTitle", "Gestionar Catalogo");
        model.addAttribute("content", "/catalogo/formCatalogo :: content");
        return "layout";
    }
}
