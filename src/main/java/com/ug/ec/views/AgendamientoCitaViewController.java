package com.ug.ec.views;

import com.ug.ec.pojos.agendamientocita.*;
import com.ug.ec.pojos.medico.MedicoDTO;
import com.ug.ec.pojos.paciente.PacienteDTO;
import com.ug.ec.service.AgendamientoCitaService;
import com.ug.ec.service.MedicoService;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/agendamiento_citas")
public class AgendamientoCitaViewController {

    @Autowired
    private AgendamientoCitaService clientService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private MedicoService medicoService;

    @GetMapping("/formAgendamientoCita")
    public String AgendamientoCitaForm(Model model) {
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("content", "agendamientoCita/formAgendamientoCita :: content");

        // 🔹 Obtener la lista de pacientes desde el servicio y enviarla al modelo
        List<PacienteDTO> pacientes = pacienteService.getAll();
        model.addAttribute("pacientes", pacientes);

        // Obtener la lista de médicos
        List<MedicoDTO> medicos = medicoService.getAll(); // Obtener médicos
        model.addAttribute("medicos", medicos); // Agregar al modelo

        return "layout/layout";
    }

    @GetMapping("/listagendamientocita")
    public String getAllAgendamientos(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "agendamientolist");
        model.addAttribute("title", "Agendamientos de Citas");
        model.addAttribute("headerTitle", "Consultar Agendamientos de Citas");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "fechaAgendamiento", "fechaCita", "hora", "citaMedica", "medico", "paciente");

        // Obtener datos del API
        List<AgendaCitaDTO> agendamiento_citas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", agendamiento_citas);

        return "layout/layout";
    }

}
