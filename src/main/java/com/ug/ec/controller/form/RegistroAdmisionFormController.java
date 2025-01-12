package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegistroAdmisionFormController {
    @GetMapping("/registroAdmision/formRegistroadmision")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formregistroadmision");
        model.addAttribute("title", "Formulario de Registro Admision");
        model.addAttribute("headerTitle", "Gestionar Registro Admision");
        model.addAttribute("content", "/registroAdmision/formRegistroadmision:: content");
        return "layout";
    }
}
