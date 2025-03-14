package com.ug.ec.views;

import com.ug.ec.pojos.establecimiento.EstablecimientoDTO;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.registroadmision.*;
import com.ug.ec.service.EstablecimientoService;
import com.ug.ec.service.RegistroAdmisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/registros_admision")
public class RegistroadmisionViewController {

    @Autowired
    private RegistroAdmisionService registroAdmisionService;

    @Autowired
    private EstablecimientoService establecimientoService;

    @GetMapping("/formRegistroadmision")
    public String formReceta(Model model) {
        model.addAttribute("tipo", "formregistroadmision");
        model.addAttribute("title", "Formulario de Registro Admision");
        model.addAttribute("headerTitle", "Gestionar Registro Admision");
        model.addAttribute("content", "/registroAdmision/formRegistroadmision:: content");

        // Obtener la lista de personas desde el servicio y enviarla al modelo
        List<EstablecimientoDTO> establecimientos = establecimientoService.getAll();
        model.addAttribute("establecimientos", establecimientos);

        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createRegistroAdmision(@ModelAttribute RegistroAdmisionSaveDTO registroAdmisionSaveDTO) {
        registroAdmisionService.create(registroAdmisionSaveDTO);
        return "redirect:/registros_admision/listregistroadmision";
    }

    @GetMapping("/listregistroadmision")
    public String getAllRegistros(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "registroadmisionlist");
        model.addAttribute("title", "Registro Admision");
        model.addAttribute("headerTitle", "Consultar Registro Admision");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "Fecha Admisión", "Observación", "Establecimiento");


        // Obtener datos del API
        List<RegistroAdmisionDTO> registros_admision = registroAdmisionService.getAll();

        model.addAttribute("headers", headers);
        model.addAttribute("rows", registros_admision);

        return "layout/layout";
    }

    @GetMapping("/editar/{id}")
    public String editarRegistroAdmision(@PathVariable("id") Long id, Model model) {
        RegistroAdmisionDTO registroAdmision = registroAdmisionService.getById(id);
        if (registroAdmision == null) {
            model.addAttribute("mensaje", "No se encontró el registro de admisión con ID: " + id);
            return "redirect:/registros_admision/listregistroadmision";
        }
        model.addAttribute("registroAdmision", registroAdmision);
        return "layout/layout";
    }

    @PutMapping("/actualizar")
    public String actualizarRegistroAdmision(@ModelAttribute RegistroAdmisionSaveDTO registroAdmisionSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            registroAdmisionService.update(registroAdmisionSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Registro de Admisión actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el registro de admisión: " + e.getMessage());
        }
        return "redirect:/registros_admision/listregistroadmision";
    }

    @DeleteMapping("/eliminar/{id}")
    public String deleteRegistroAdmision(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            registroAdmisionService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Registro de Admisión eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el registro de admisión: " + e.getMessage());
        }
        return "redirect:/registros_admision/listregistroadmision";
    }
}
