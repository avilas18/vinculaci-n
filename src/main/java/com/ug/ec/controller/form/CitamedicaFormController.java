package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class CitamedicaFormController {
    @GetMapping("/citaMedica/formCitaMedica")
    public String formCitaMedica(Model model) {
        model.addAttribute("tipo", "formcita");
        model.addAttribute("title", "Formulario de Cita Medica");
        model.addAttribute("headerTitle", "Gestionar Cita Medica");
        model.addAttribute("content", "/citaMedica/formCitaMedica :: content");
        return "layout";
    }
}
