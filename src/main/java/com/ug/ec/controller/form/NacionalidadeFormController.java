package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NacionalidadeFormController {
    @GetMapping("/Nacionalidades/formNacionalidades")
    public String NacionalidadesForm(Model model) {
        model.addAttribute("tipo", "formnacionalidades");
        model.addAttribute("title", "Formulario Nacionalidades etnicas");
        model.addAttribute("headerTitle", "Gestionar Nacionalidades etnicas");
        model.addAttribute("content", "Nacionalidades/formNacionalidades :: content");
        return "layout";
    }
}
