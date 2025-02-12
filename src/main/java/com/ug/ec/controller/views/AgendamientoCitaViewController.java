package com.ug.ec.controller.views;

import com.ug.ec.dto.agendamiento_cita.AgendamientoCitaDto;
import com.ug.ec.service.AgendamientoCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/agendamiento_citas")
public class AgendamientoCitaViewController {

    @Autowired
    private AgendamientoCitaService agendamientoCitaService;

    @GetMapping("/formAgendamientoCita")
    public String AgendamientoCitaForm(Model model) {
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("headerTitle", "Gestionar Agendamientos de Citas");
        model.addAttribute("content", "agendamientoCita/formAgendamientoCita :: content");
        return "layout";
    }

    @GetMapping("/listagendamientocita")
    public String getAllAgendamientos(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "agendamientolist");
        model.addAttribute("title", "Agendamientos de Citas");
        model.addAttribute("headerTitle", "Consultar Agendamientos de Citas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "ID Cita Médica", "ID Médico", "ID Paciente", "Fecha de Agendamiento", "Fecha de Cita", "Hora");

        // Obtener datos del API
        List<AgendamientoCitaDto> agendamiento_citas = agendamientoCitaService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", agendamiento_citas);

        return "layout";
    }

}
