package com.ug.ec.controller.views;

import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/pacientes")
public class PacienteViewController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        return "layout";
    }

    @GetMapping("/list")
    public String getAllPacientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "pacienteslist");
        model.addAttribute("title", "Pacientes");
        model.addAttribute("headerTitle", "Consultar Pacientes");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Primer Apellido", "Segundo Apellido", "Primer Nombre", "Cédula", "Barrio",
                "Nacionalidad Étnica", "Condición Edad", "Calle Principal", "Calle Secundaria", "Referencia");

        // Obtener datos del API
        List<PacienteDto> pacientes = pacienteService.getAll();

        // Agregar los datos al modelo
        model.addAttribute("headers", headers);
        model.addAttribute("rows", pacientes);

        return "layout";
    }
}
