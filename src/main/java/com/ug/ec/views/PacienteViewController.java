package com.ug.ec.views;

import com.ug.ec.pojos.barrio.BarrioDTO;
import com.ug.ec.pojos.canton.CantonDTO;
import com.ug.ec.pojos.nacionalidadetnica.NacionalidadEtnicaDTO;
import com.ug.ec.pojos.paciente.*;
import com.ug.ec.pojos.parroquia.ParroquiaDTO;
import com.ug.ec.pojos.persona.PersonaDTO;
import com.ug.ec.pojos.provincia.ProvinciaDTO;
import com.ug.ec.pojos.usuario.UsuarioDTO;
import com.ug.ec.service.*;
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

    @Autowired
    private PersonaService personaService;

    @Autowired
    private ProvinciaService provinciaService;
    @Autowired
    private CantonService cantonService;
    @Autowired
    private ParroquiaService parroquiaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private NacionalidadEtnicaService nacionalidadEtnicaService;

    @Autowired
    private BarrioService barrioService;

    @GetMapping("/formPacientes")
    public String personaPacienteForm(Model model) {
        model.addAttribute("tipo", "formpaciente");
        model.addAttribute("title", "Formulario Paciente");
        model.addAttribute("headerTitle", "Gestionar Paciente");
        model.addAttribute("content", "pacientes/formPacientes :: content");

        // Obtener la lista de personas desde el servicio y enviarla al modelo
        List<PersonaDTO> personas = personaService.getAll();
        model.addAttribute("personas", personas);

        // 🔹 Obtener la lista de provincias y enviarla a la vista
        List<ProvinciaDTO> provincias = provinciaService.getAll();
        model.addAttribute("provincias", provincias);

        // 🔹 Obtener la lista de provincias y enviarla a la vista
        List<CantonDTO> cantones = cantonService.getAll();
        model.addAttribute("cantones", cantones);

        // 🔹 Obtener la lista de provincias y enviarla a la vista
        List<ParroquiaDTO> parroquias = parroquiaService.getAll();
        model.addAttribute("parroquias", parroquias);

        // Obtener la lista de usuarios
        List<UsuarioDTO> usuarios = usuarioService.getAll();
        model.addAttribute("usuarios", usuarios);

        // Obtener la lista de nacionalidades étnicas
        List<NacionalidadEtnicaDTO> nacionalidadesEtnicas = nacionalidadEtnicaService.getAll();
        model.addAttribute("nacionalidadesEtnicas", nacionalidadesEtnicas);

        List<BarrioDTO> barrios = barrioService.getAll();
        model.addAttribute("barrios", barrios);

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


        List<String> headers = List.of("Cedula", "Paciente", "Usuario", "Edad","Origen Étnico","Fecha Nacimiento",
                "Lugar Nacimiento", "Parentezco", "Observaciones");


        List<PacienteDTO> pacientes = clientService.getAll();


        model.addAttribute("headers", headers);
        model.addAttribute("rows", pacientes);


        model.addAttribute("personas", personaService.getAll());
        model.addAttribute("usuarios", usuarioService.getAll());
        model.addAttribute("nacionalidadesEtnicas", nacionalidadEtnicaService.getAll());
        model.addAttribute("barrios", barrioService.getAll());
        model.addAttribute("provincias", provinciaService.getAll());
        model.addAttribute("cantones", cantonService.getAll());
        model.addAttribute("parroquias", parroquiaService.getAll());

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
