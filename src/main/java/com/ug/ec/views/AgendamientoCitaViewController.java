package com.ug.ec.views;

import com.ug.ec.pojos.agendamientocita.AgendaCitaDTO;
import com.ug.ec.pojos.agendamientocita.AgendaCitaSaveDTO;
import com.ug.ec.pojos.citamedica.CitaMedicaDTO;
import com.ug.ec.pojos.citamedica.CitaMedicaSaveDTO;
import com.ug.ec.service.AgendamientoCitaService;
import com.ug.ec.service.CitaMedicaService;
import com.ug.ec.service.MedicoService;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    @Autowired
    private CitaMedicaService citaMedicaService;

    @GetMapping("/formAgendamientoCita")
    public String agendamientoCitaForm(Model model) {
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("headerTitle", "Gestionar Agendamiento de Citas");
        model.addAttribute("content", "fragments/agendamientoCitaform :: agendamientoCitaform");

        model.addAttribute("pacientes", pacienteService.getAll());
        model.addAttribute("medicos", medicoService.getAll());
        model.addAttribute("Citamedicas", citaMedicaService.getAll());

        model.addAttribute("agendamientoCita", new AgendaCitaSaveDTO());
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createAgendamientoCita(@ModelAttribute AgendaCitaSaveDTO agendamientoCitaSaveDTO,
                                         RedirectAttributes redirectAttributes) {
        try {
            // Convertimos el String 'fechaAgendamiento' a LocalDateTime
            String fechaAgendamientoStr = agendamientoCitaSaveDTO.getFechaAgendamiento();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd // HH:mm:ss");
            LocalDateTime fechaAgendamiento = LocalDateTime.parse(fechaAgendamientoStr, formatter);

            // Actualizamos el DTO con la fecha convertida
            agendamientoCitaSaveDTO.setFechaAgendamiento(fechaAgendamiento.toString());

            // Guardamos el objeto
            clientService.create(agendamientoCitaSaveDTO);
            redirectAttributes.addFlashAttribute("message", "Agendamiento de cita creado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear el agendamiento: " + e.getMessage());
        }
        return "redirect:/agendamiento_citas/listagendamientocita";
    }


    @GetMapping("/listagendamientocita")
    public String getAllAgendamientos(Model model) {
        model.addAttribute("tipo", "agendamientolist");
        model.addAttribute("title", "Agendamientos de Citas");
        model.addAttribute("headerTitle", "Consultar Agendamientos de Citas");
        model.addAttribute("content", "fragments/datatable :: datatableAgendamientoCita(title = 'Agendamientos de Citas', headers = ${headers}, items = ${rows})");

        List<String> headers = List.of("Médico", "Paciente", "Motivo Consulta","Fecha Agendamiento", "Fecha Cita", "Hora" , "Acciones");
        List<AgendaCitaDTO> agendamientoCitas = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", agendamientoCitas);

        model.addAttribute("pacientes", pacienteService.getAll());
        model.addAttribute("medicos", medicoService.getAll());
        model.addAttribute("Citamedicas", citaMedicaService.getAll());

        return "layout/layout";
    }

    // Edit Agendamiento
    @GetMapping("/editar/{id}")
    public String editAgendamientoCita(@PathVariable("id") Long id, Model model) {
        AgendaCitaDTO agendamiento = clientService.getById(id);
        if (agendamiento == null) {
            model.addAttribute("error", "No se encontró el agendamiento con ID: " + id);
            return "redirect:/agendamiento_citas/listagendamientocita";
        }
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Editar Agendamiento Cita");
        model.addAttribute("headerTitle", "Editar Agendamiento de Citas");
        model.addAttribute("content", "fragments/agendamientoCitaform :: agendamientoCitaform");

        model.addAttribute("pacientes", pacienteService.getAll());
        model.addAttribute("medicos", medicoService.getAll());
        model.addAttribute("Citamedicas", citaMedicaService.getAll());
        model.addAttribute("agendamientoCita", agendamiento);

        return "layout/layout";
    }

    // Update Agendamiento
    @PutMapping("/actualizar")
    public String updateAgendamientoCita(@ModelAttribute AgendaCitaSaveDTO agendamientoCitaSaveDTO,
                                         RedirectAttributes redirectAttributes) {
        try {
            clientService.update(agendamientoCitaSaveDTO);
            redirectAttributes.addFlashAttribute("message", "Agendamiento actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar el agendamiento: " + e.getMessage());
        }
        return "redirect:/agendamiento_citas/listagendamientocita";
    }

    // Delete Agendamiento
    @DeleteMapping("/eliminar/{id}")
    public String deleteAgendamientoCita(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("message", "Agendamiento eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar el agendamiento: " + e.getMessage());
        }
        return "redirect:/agendamiento_citas/listagendamientocita";
    }
}