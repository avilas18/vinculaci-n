package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MedicamentoFormController {
    @GetMapping("/medicamento/formMedicamento")
    public String MedicamentoForm(Model model) {
        model.addAttribute("tipo", "formmedicamento");
        model.addAttribute("title", "Formulario de medicamentos");
        model.addAttribute("headerTitle", "Gestionar Medicamentos");
        model.addAttribute("content", "medicamento/formMedicamento :: content");
        return "layout";
    }
}
