package com.ug.ec.views;

import com.ug.ec.pojos.establecimiento.EstablecimientoSaveDTO;
import com.ug.ec.pojos.medico.*;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.persona.PersonaSaveDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.pojos.usuario.UsuarioSaveDTO;
import com.ug.ec.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/medicos")
public class MedicoViewController {

    @Autowired
    private MedicoService clientService;

    @Autowired
    private PersonaService personaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private EstablecimientoService establecimientoService;

    @Autowired
    private RolService rolService;

    @GetMapping("/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");

        // Obtener todas las personas
        List<PersonaDTO> personas = personaService.getAll();

        // Obtener todos los médicos
        List<MedicoDTO> medicos = clientService.getAll();

        // Obtener todos los pacientes
        List<UsuarioDTO> usuarios = usuarioService.getAll();

        // Filtrar las personas que no están asociadas ni a un médico ni a un paciente
        List<PersonaDTO> personasFiltradas = personas.stream()
                .filter(persona -> medicos.stream().noneMatch(medico -> medico.getPersona().getId().equals(persona.getId())))
                .filter(persona -> usuarios.stream().noneMatch(usuario -> usuario.getPaciente() != null && usuario.getPaciente().getPersona().getId().equals(persona.getId())))
                .collect(Collectors.toList());

        model.addAttribute("personas", personasFiltradas);
        model.addAttribute("usuarios", usuarioService.getAll());
        model.addAttribute("establecimientos", establecimientoService.getAll());
        model.addAttribute("roles", rolService.getAll());

        model.addAttribute("medico", new MedicoSaveDTO());
        model.addAttribute("persona", new PersonaSaveDTO());
        model.addAttribute("usuario", new UsuarioSaveDTO());
        model.addAttribute("establecimiento", new EstablecimientoSaveDTO());

        return "layout/layout";
    }





    @PostMapping("/guardar")
    public String createMedico(
            @RequestParam("especialidad") String especialidad,
            @RequestParam("persona") Long persona,
            @RequestParam("usuario") Long usuario,
            RedirectAttributes redirectAttributes) {
        try {
            MedicoSaveDTO medicoSaveDTO = new MedicoSaveDTO();
            medicoSaveDTO.setEspecialidad(especialidad);
            medicoSaveDTO.setPersona(persona);
            medicoSaveDTO.setUsuario(usuario);

            clientService.create(medicoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Médico guardado exitosamente.");
            return "redirect:/medicos/list"; // Redirige si todo está bien
        } catch (Exception e) {
            String errorMessage = e.getMessage();

            // Verificar si el error es por clave duplicada
            if (errorMessage.contains("Duplicate entry") && errorMessage.contains("medicos")) {
                redirectAttributes.addFlashAttribute("mensaje",
                        "Error: No es posible ingresar este médico porque ya existe un médico con la misma persona o usuario.");
            } else {
                redirectAttributes.addFlashAttribute("mensaje", "Error al guardar el médico: " + errorMessage);
            }

            return "redirect:/medicos/formMedico"; // Redirige con el error
        }
    }


    @GetMapping("/list")
    public String getAllMedicos(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "medicoslist");
        model.addAttribute("title", "Medicos");
        model.addAttribute("headerTitle", "Consultar Medicos");
        List<String> headers = List.of("Cedula","Médico", "Usuario",  "Especialidad");

        List<MedicoDTO> medicos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicos);

        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());
        model.addAttribute("establecimientos", establecimientoService.getAll());
        model.addAttribute("roles", rolService.getAll());

        return "layout/layout";
    }


    @GetMapping("/calendarioMedico")
    public String calendarioMedicos(Model model) {
        model.addAttribute("tipo", "calendariomedico");
        model.addAttribute("title", "Calendario de Médicos");
        model.addAttribute("headerTitle", "Horarios Disponibles");
        model.addAttribute("content", "medico/calendarioMedico :: content");
        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarMedico(@PathVariable("id") Long id, Model model) {
        MedicoDTO medico = clientService.getById(id);
        if (medico == null) {
            model.addAttribute("mensaje", "No se encontró el médico con ID: " + id);
            return "redirect:/medicos/list";
        }
        model.addAttribute("medico", medico);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarMedico(@ModelAttribute MedicoSaveDTO medicoSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            System.out.println("Especialidad recibida: " + medicoSaveDTO.getEspecialidad());
            if (medicoSaveDTO.getEspecialidad() == null || medicoSaveDTO.getEspecialidad().isEmpty()) {
                throw new Exception("La especialidad no puede estar vacía");
            }
            clientService.update(medicoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Médico actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: No se puede completar la actualización porque ya existe un médico registrado con esa persona.");
        }
        return "redirect:/medicos/list";
    }



    @DeleteMapping("/eliminar/{id}")
    public String deleteMedico(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Médico eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el médico: " + e.getMessage());
        }
        return "redirect:/medicos/list";
    }



}