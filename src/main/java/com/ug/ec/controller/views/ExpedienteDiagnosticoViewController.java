package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ExpedienteDiagnosticoController;
import com.ug.ec.dto.AgendamientoCitaDto;
import com.ug.ec.dto.ExpedienteDiagnosticoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/expediente_diagnostico")
public class ExpedienteDiagnosticoViewController {

    @Autowired
    private ExpedienteDiagnosticoController expedienteDiagnosticoController;

    @GetMapping("/list")
    public String getAllExpedientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "expedientediagnosticolist");
        model.addAttribute("title", "Expedientes Diagnósticos");
        model.addAttribute("headerTitle", "Consultar Expedientes Diagnósticos");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID Expediente", "ID Médico", "Edad", "Peso", "Altura", "Presión Arterial", "Fecha de Creación");

        // Obtener datos del API
        ResponseEntity<List<ExpedienteDiagnosticoDto>> response = expedienteDiagnosticoController.getAll();
        List<ExpedienteDiagnosticoDto> expedientesDiagnosticos = response.getBody();
        List<ExpedienteDiagnosticoDto> expedientesDiagnosticosValue = new ArrayList<>();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", expedientesDiagnosticos);

        return "layout";
    }
}
