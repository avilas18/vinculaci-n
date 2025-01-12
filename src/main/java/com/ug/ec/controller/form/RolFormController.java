package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RolFormController {
    @GetMapping("/rol/formRoles")
    public String RolForm (Model model) {
        model.addAttribute("tipo", "formrol");
        model.addAttribute("title", "Formulario Rol");
        model.addAttribute("headerTitle", "Gestionar Rol");
        model.addAttribute("content", "rol/formRoles :: content");
        return "layout";
    }
}
