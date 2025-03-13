package com.ug.ec.views;

import com.ug.ec.pojos.paciente.*;
import com.ug.ec.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/pacientes")
public class PacienteViewController {

    @Autowired
    private PacienteService clientService;

    @GetMapping("/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String createPaciente(@ModelAttribute PacienteSaveDTO pacienteSaveDTO) {
        clientService.create(pacienteSaveDTO);
        return "redirect:/pacientes/list";
    }

    @GetMapping("/list")
    public String getAllPacientes(Model model) {
        // Configuración de la vista
        model.addAttribute("tipo", "pacienteslist");
        model.addAttribute("title", "Pacientes");
        model.addAttribute("headerTitle", "Consultar Pacientes");

        // Cabeceras de la tabla
        List<String> headers = List.of("ID", "fechaNacimiento", "lugarNacimiento", "edad", "callePrincipal", "calleSecundaria",
                "referenciaLugar", "usuario", "persona", "nacionalidadEtnica", "barrio");

        // Obtener datos del API
        List<PacienteDTO> pacientes = clientService.getAll();

        // Agregar los datos al modelo
        model.addAttribute("headers", headers);
        model.addAttribute("rows", pacientes);

        return "layout/layout";
    }

    // Editar paciente
    @GetMapping("/editar/{id}")
    public String editarPaciente(@PathVariable("id") Long id, Model model) {
        PacienteDTO paciente = clientService.getById(id);
        if (paciente == null) {
            model.addAttribute("mensaje", "No se encontró el paciente con ID: " + id);
            return "redirect:/pacientes/list";
        }
        model.addAttribute("paciente", paciente);
        return "layout/layout";
    }

    // Actualizar paciente
    @PutMapping("/actualizar")
    public String actualizarPaciente(@ModelAttribute PacienteSaveDTO pacienteSaveDTO, RedirectAttributes redirectAttributes) {
        try {
            clientService.update(pacienteSaveDTO);
            redirectAttributes.addFlashAttribute("mensaje", "Paciente actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar el paciente: " + e.getMessage());
        }
        return "redirect:/pacientes/list";
    }

    // Eliminar paciente
    @DeleteMapping("/eliminar/{id}")
    public String deletePaciente(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            clientService.delete(id);
            redirectAttributes.addFlashAttribute("mensaje", "Paciente eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar el paciente: " + e.getMessage());
        }
        return "redirect:/pacientes/list";
    }
}
