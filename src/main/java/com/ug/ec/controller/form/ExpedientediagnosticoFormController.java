package com.ug.ec.controller.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ExpedientediagnosticoFormController {
    @GetMapping("/expedienteDiagnostico/formExpedienteDiagnostico")
    public String ExpedienteDiagnosticoForm(Model model) {
        model.addAttribute("tipo", "formexpedienteDiagnostico");
        model.addAttribute("title", "Formulario Expediente Diagnóstico");
        model.addAttribute("headerTitle", "Gestionar Expediente Diagnóstico");
        model.addAttribute("content", "expedienteDiagnostico/formExpedienteDiagnostico :: content");
        return "layout";
    }

}
