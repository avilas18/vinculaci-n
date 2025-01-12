package com.ug.ec.controller.form;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PacienteFormController {


    @GetMapping("/pacientes/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        return "layout";
    }

}
