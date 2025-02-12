package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ExpedienteDiagnosticoController;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.service.ExpedienteDiagnosticoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/expedientes_diagnosticos")
public class ExpedienteDiagnosticoViewController {

    @Autowired
    private ExpedienteDiagnosticoController expedienteDiagnosticoController;

    @GetMapping("/formExpedienteDiagnostico")
    public String ExpedienteDiagnosticoForm(Model model) {
        model.addAttribute("tipo", "formexpedienteDiagnostico");
        model.addAttribute("title", "Formulario Expediente Diagnóstico");
        model.addAttribute("headerTitle", "Gestionar Expediente Diagnóstico");
        model.addAttribute("content", "expedienteDiagnostico/formExpedienteDiagnostico :: content");
        return "layout";
    }

    @GetMapping("/listexpedientediagnostico")
    public String getAllExpedientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "expedientediagnosticolist");
        model.addAttribute("title", "Expedientes Diagnósticos");
        model.addAttribute("headerTitle", "Consultar Expedientes Diagnósticos");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID Expediente", "ID Médico", "Edad", "Peso", "Altura", "Presión Arterial", "Fecha de Creación");

        // Obtener datos del API
        ResponseEntity<List<ExpedienteDiagnosticoDto>> responseEntity = expedienteDiagnosticoController.getAllExpedienteDiagnosticos();
        List<ExpedienteDiagnosticoDto> expedientes_diagnosticos = responseEntity.getBody();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", expedientes_diagnosticos);

        return "layout";
    }
}
