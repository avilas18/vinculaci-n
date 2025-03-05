package com.ug.ec.views;


import com.ug.ec.pojos.expediente.*;
import com.ug.ec.service.ExpedienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/expedientes")
public class ExpedienteViewController {

    @Autowired
    private ExpedienteService clientService;

    @GetMapping("/formExpedientes")
    public String ExpedienteForm(Model model) {
        model.addAttribute("tipo", "formexpediente");
        model.addAttribute("title", "Formulario Expediente");
        model.addAttribute("headerTitle", "Gestionar Expediente");
        model.addAttribute("content", "expediente/formExpedientes :: content");
        return "layout";
    }

    @PostMapping("/guardar")
    public String createExpediente(@ModelAttribute ExpedienteSaveDTO expedienteSaveDTO) {
        clientService.create(expedienteSaveDTO);
        return "redirect:/expedientes/listexpediente";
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
        List<ExpedienteDTO> expedientesValue = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", expedientesValue);

        return "layout";
    }
}
