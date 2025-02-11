package com.ug.ec.controller.views;

import com.ug.ec.controller.apis.ExpedienteController;
import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.provincia.ProvinciaDto;
import com.ug.ec.service.ExpedienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/expedientes")
public class ExpedienteViewController {

    @Autowired
    private ExpedienteController expedienteController;

    @GetMapping("/formExpedientes")
    public String ExpedienteForm(Model model) {
        model.addAttribute("tipo", "formexpediente");
        model.addAttribute("title", "Formulario Expediente");
        model.addAttribute("headerTitle", "Gestionar Expediente");
        model.addAttribute("content", "expediente/formExpedientes :: content");
        return "layout";
    }

    @GetMapping("/listexpediente")
    public String getAllExpedientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "expedienteslist");
        model.addAttribute("title", "Expedientes");
        model.addAttribute("headerTitle", "Consultar Expedientes");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Observaciones", "Estado", "Fecha de Creación", "Fecha de Modificación", "ID del Paciente");

        // Obtener datos del API de provincias
        ResponseEntity<List<ExpedienteDto>> responseEntity = expedienteController.getAllExpedientes();
        List<ExpedienteDto> expedientesValue = responseEntity.getBody();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", expedientesValue);

        return "layout";
    }
}
