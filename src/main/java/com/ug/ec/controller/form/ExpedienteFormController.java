package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExpedienteFormController {
    @GetMapping("/expediente/formExpedientes")
    public String ExpedienteForm(Model model) {
        model.addAttribute("tipo", "formexpediente");
        model.addAttribute("title", "Formulario Expediente");
        model.addAttribute("headerTitle", "Gestionar Expediente");
        model.addAttribute("content", "expediente/formExpedientes :: content");
        return "layout";
    }
}
