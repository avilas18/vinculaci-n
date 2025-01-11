package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ProvinciaFormController {
    @GetMapping("/provincia/formProvincia")
    public String formProvincia(Model model) {
        model.addAttribute("tipo", "formprovincia");
        model.addAttribute("title", "Formulario Provincia");
        model.addAttribute("headerTitle", "Gestionar Localidad");
        model.addAttribute("content", "provincia/formProvincia :: content");
        return "layout";
    }
}
