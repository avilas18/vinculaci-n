package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AgendamientocitaFormController {
    @GetMapping("/agendamientoCita/formAgendamientoCita")
    public String AgendamientoCitaForm(Model model) {
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("headerTitle", "Gestionar Agendamientos de Citas");
        model.addAttribute("content", "agendamientoCita/formAgendamientoCita :: content");
        return "layout";
    }
}
