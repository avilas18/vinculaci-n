package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class PersonasFormController {
    @GetMapping("/personas/form")
    public String personaForm(Model model) {
        model.addAttribute("tipo", "personas");
        model.addAttribute("title", "Formulario Persona");
        model.addAttribute("headerTitle", "Gestionar Persona");
        model.addAttribute("content", "personas/form :: content");
        return "layout";
    }

}
