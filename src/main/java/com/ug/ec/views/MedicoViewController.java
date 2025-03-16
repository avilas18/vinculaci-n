package com.ug.ec.views;

import com.ug.ec.pojos.medico.*;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.service.MedicoService;
import com.ug.ec.service.PersonaService;
import com.ug.ec.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Arrays;

@Controller
@RequestMapping("/medicos")
public class MedicoViewController {

    @Autowired
    private MedicoService clientService;

    @Autowired
    private PersonaService personaService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/formMedico")
    public String formMedico(Model model) {
        model.addAttribute("tipo", "formmedico");
        model.addAttribute("title", "Formulario de Medicos");
        model.addAttribute("headerTitle", "Gestionar Medicos");
        model.addAttribute("content", "medico/formMedico :: content");

        // Obtener la lista de personas desde el servicio y enviarla al modelo
        List<PersonaDTO> personas = personaService.getAll();
        model.addAttribute("personas", personas);

        // Obtener la lista de usuarios
        List<UsuarioDTO> usuarios = usuarioService.getAll();
        model.addAttribute("usuarios", usuarios);

        return "layout/layout";
    }

    @GetMapping("/listMedico")
    public String getAllMedicos(Model model) {
        // Cabeceras de la tabla de Medicos
        model.addAttribute("tipo", "medicolist");
        model.addAttribute("title", "Medicos");
        model.addAttribute("headerTitle", "Consultar Medicos");
        List<String> headers = List.of("Cedula","Médico", "Usuario",  "Especialidad", "Firma", "Sello");

        List<MedicoDTO> medicos = clientService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", medicos);

        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());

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
            clientService.update(medicoSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Médico actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el médico: " + e.getMessage());
        }
        return "redirect:/medico/list";
    }

    @DeleteMapping("/eliminar/{id}")
    public String deleteMedico(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Médico eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el médico: " + e.getMessage());
        }
        return "redirect:/medico/list";
    }



}