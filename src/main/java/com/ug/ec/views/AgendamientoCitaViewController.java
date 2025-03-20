package com.ug.ec.views;

import com.ug.ec.pojos.agendamientocita.*;
import com.ug.ec.pojos.citamedica.CitaMedicaDTO;
import com.ug.ec.pojos.citamedica.CitaMedicaSaveDTO;
import com.ug.ec.service.AgendamientoCitaService;
import com.ug.ec.service.CitaMedicaService;
import com.ug.ec.service.MedicoService;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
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
    public String AgendamientoCitaForm(Model model) {
        // Establecer los atributos del modelo
        model.addAttribute("tipo", "formagendamientoCita");
        model.addAttribute("title", "Formulario Agendamiento Cita");
        model.addAttribute("content", "agendamientoCita/formAgendamientoCita :: content");

        // Agregar las listas necesarias al modelo
        model.addAttribute("pacientes", pacienteService.getAll());
        model.addAttribute("medicos", medicoService.getAll());
        model.addAttribute("Citamedicas", citaMedicaService.getAll());  // Aquí se pasa la lista de citas médicas

        // Crear un nuevo objeto de tipo CitaMedicaSaveDTO
        model.addAttribute("Citamedicas", new CitaMedicaSaveDTO()); // Este objeto se usa para el formulario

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

        model.addAttribute("pacientes", pacienteService.getAll());
        model.addAttribute("medicos", medicoService.getAll());
        model.addAttribute("Citamedicas", citaMedicaService.getAll());


        model.addAttribute("headers", headers);
        model.addAttribute("rows", agendamiento_citas);

        return "layout/layout";
    }

//    return "redirect:/agendamiento_citas/listagendamientocita";

    @PostMapping("/guardar")
    public String crearCita(@ModelAttribute CitaMedicaSaveDTO dto, SessionStatus sessionStatus, RedirectAttributes redirectAttributes) {
        try {
            CitaMedicaDTO citaGuardada = citaMedicaService.create(dto);

            if (citaGuardada == null) {
                redirectAttributes.addFlashAttribute("error", "Error al crear la cita médica.");
                return "redirect:/agendamiento_citas/listagendamientocita";
            }

            redirectAttributes.addFlashAttribute("message", "La cita médica ha sido creada correctamente.");
            sessionStatus.setComplete();
            return "redirect:/agendamiento_citas/listagendamientocita";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error inesperado: " + e.getMessage());
            return "redirect:/agendamiento_citas/listagendamientocita";
        }
    }



}
