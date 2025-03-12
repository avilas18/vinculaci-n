package com.ug.ec.views;

import com.ug.ec.pojos.expedientediagnostico.*;
import com.ug.ec.service.ExpedienteDiagnosticoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/expedientes_diagnosticos")
public class ExpedienteDiagnosticoViewController {

    @Autowired
    private ExpedienteDiagnosticoService clientService;

    @GetMapping("/formExpedienteDiagnostico")
    public String ExpedienteDiagnosticoForm(Model model) {
        model.addAttribute("tipo", "formexpedienteDiagnostico");
        model.addAttribute("title", "Formulario Expediente Diagnóstico");
        model.addAttribute("headerTitle", "Gestionar Expediente Diagnóstico");
        model.addAttribute("content", "expedienteDiagnostico/formExpedienteDiagnostico :: content");
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createExpedienteDiagnostico(@ModelAttribute ExpedienteDiagnosticoSaveDTO expedienteDiagnosticoSaveDTO) {
        clientService.create(expedienteDiagnosticoSaveDTO);
        return "redirect:/expedientes_diagnostico/listexpedientediagnostico";
    }



    @GetMapping("/listexpedientediagnostico")
    public String getAllExpedientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "expedientediagnosticolist");
        model.addAttribute("title", "Expedientes Diagnósticos");
        model.addAttribute("headerTitle", "Consultar Expedientes Diagnósticos");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID Expediente", "Edad", "Peso", "Altura", "Presión Arterial","medico", "expediente");

        // Obtener datos del API
        List<ExpedienteDiagnosticoDTO> expedientes_diagnosticos = clientService.getAll();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", expedientes_diagnosticos);

        return "layout/layout";
    }
}
